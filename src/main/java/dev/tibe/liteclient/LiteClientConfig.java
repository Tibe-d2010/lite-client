package dev.tibe.liteclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ThreadLocalRandom;

/**
 * All settings for Lite Client. One instance lives in memory, loaded once at
 * startup and written to config/lite-client.json whenever a value changes.
 *
 * Boost mode is applied on top of the saved values in the effective getters,
 * so turning Boost off always restores what the player saved.
 */
public final class LiteClientConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final String FILE_NAME = "lite-client.json";

	private static LiteClientConfig instance = new LiteClientConfig();
	private static Path filePath;

	// Saved values. These are the values the config screen edits.
	public int particlePercent = 100;
	public boolean skipWeather = false;
	public int mobDistance = 64;
	public int smallDistance = 0;
	public boolean reduceFog = false;
	public boolean reduceClouds = false;
	public boolean boost = false;
	public boolean showHud = false;

	// Render counters. Only touched on the client render thread.
	private static int hiddenThisFrame;
	private static int lastHiddenCount;

	// Values used by Boost mode when it is on.
	private static final int BOOST_PARTICLES = 0;
	private static final int BOOST_MOB_DISTANCE = 32;
	private static final int BOOST_SMALL_DISTANCE = 16;

	private LiteClientConfig() {
	}

	public static LiteClientConfig get() {
		return instance;
	}

	public static void load() {
		filePath = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
		LiteClientConfig loaded = new LiteClientConfig();

		if (Files.isRegularFile(filePath)) {
			try {
				String text = Files.readString(filePath, StandardCharsets.UTF_8);
				JsonObject json = JsonParser.parseString(text).getAsJsonObject();
				loaded.read(json);
			} catch (Exception e) {
				LiteClient.LOGGER.warn("Could not read {}, using defaults", filePath, e);
				loaded = new LiteClientConfig();
			}
		}

		loaded.clamp();
		instance = loaded;
		instance.save();
	}

	public void save() {
		if (filePath == null) {
			return;
		}

		clamp();

		try {
			Files.createDirectories(filePath.getParent());
			Files.writeString(filePath, GSON.toJson(write()), StandardCharsets.UTF_8);
		} catch (Exception e) {
			LiteClient.LOGGER.warn("Could not save {}", filePath, e);
		}
	}

	private void read(JsonObject json) {
		particlePercent = getInt(json, "particlePercent", particlePercent);
		skipWeather = getBool(json, "skipWeather", skipWeather);
		mobDistance = getInt(json, "mobDistance", mobDistance);
		smallDistance = getInt(json, "smallDistance", smallDistance);
		reduceFog = getBool(json, "reduceFog", reduceFog);
		reduceClouds = getBool(json, "reduceClouds", reduceClouds);
		boost = getBool(json, "boost", boost);
		showHud = getBool(json, "showHud", showHud);
	}

	private JsonObject write() {
		JsonObject json = new JsonObject();
		json.addProperty("particlePercent", particlePercent);
		json.addProperty("skipWeather", skipWeather);
		json.addProperty("mobDistance", mobDistance);
		json.addProperty("smallDistance", smallDistance);
		json.addProperty("reduceFog", reduceFog);
		json.addProperty("reduceClouds", reduceClouds);
		json.addProperty("boost", boost);
		json.addProperty("showHud", showHud);
		return json;
	}

	private static int getInt(JsonObject json, String key, int fallback) {
		try {
			return json.has(key) ? json.get(key).getAsInt() : fallback;
		} catch (Exception e) {
			return fallback;
		}
	}

	private static boolean getBool(JsonObject json, String key, boolean fallback) {
		try {
			return json.has(key) ? json.get(key).getAsBoolean() : fallback;
		} catch (Exception e) {
			return fallback;
		}
	}

	public void clamp() {
		particlePercent = Math.clamp(particlePercent, 0, 100);
		mobDistance = Math.clamp(mobDistance, 0, 256);
		smallDistance = Math.clamp(smallDistance, 0, 256);
		if (mobDistance > 0 && mobDistance < 8) {
			mobDistance = 8;
		}
		if (smallDistance > 0 && smallDistance < 8) {
			smallDistance = 8;
		}
	}

	// Effective values: Boost wins while it is on.

	public int effectiveParticlePercent() {
		return boost ? BOOST_PARTICLES : particlePercent;
	}

	public boolean effectiveSkipWeather() {
		return boost || skipWeather;
	}

	public int effectiveMobDistance() {
		return boost ? BOOST_MOB_DISTANCE : mobDistance;
	}

	public int effectiveSmallDistance() {
		return boost ? BOOST_SMALL_DISTANCE : smallDistance;
	}

	public boolean effectiveReduceFog() {
		return boost || reduceFog;
	}

	public boolean effectiveReduceClouds() {
		return boost || reduceClouds;
	}

	// Render helpers. These never change game state; they only hide visuals.

	/**
	 * True when an entity should not be drawn this frame. Players are never hidden.
	 */
	public static boolean shouldHideEntity(Entity entity, double camX, double camY, double camZ) {
		if (entity instanceof Player) {
			return false;
		}

		LiteClientConfig cfg = instance;

		// Plain math on purpose: Entity.distanceToSqr pulled in an API type on
		// some 26.x versions that is not needed here.
		double dx = entity.getX() - camX;
		double dy = entity.getY() - camY;
		double dz = entity.getZ() - camZ;
		double distanceSq = dx * dx + dy * dy + dz * dz;

		if (entity instanceof LivingEntity) {
			int limit = cfg.effectiveMobDistance();
			if (limit > 0 && distanceSq > (double) limit * limit) {
				return true;
			}
		}

		if (entity instanceof ExperienceOrb || entity instanceof ItemEntity) {
			int limit = cfg.effectiveSmallDistance();
			if (limit > 0 && distanceSq > (double) limit * limit) {
				return true;
			}
		}

		return false;
	}

	public static void countHidden() {
		hiddenThisFrame++;
	}

	public static void endFrame() {
		lastHiddenCount = hiddenThisFrame;
		hiddenThisFrame = 0;
	}

	public static int getLastHiddenCount() {
		return lastHiddenCount;
	}

	/**
	 * True when a new particle should be thrown away, based on the particle amount.
	 */
	public static boolean shouldSkipParticle() {
		int percent = instance.effectiveParticlePercent();
		if (percent >= 100) {
			return false;
		}
		if (percent <= 0) {
			return true;
		}
		return ThreadLocalRandom.current().nextInt(100) >= percent;
	}
}
