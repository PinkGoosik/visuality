package visuality.config;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.TextColor;

public class VisualityConfig {
	public static final ArrayList<String> DEFAULT_HIT_PARTICLES = new ArrayList<>(List.of(
			"minecraft:skeleton/visuality:bone", "minecraft:skeleton_horse/visuality:bone",
			"minecraft:stray/visuality:bone", "minecraft:wither_skeleton/visuality:wither_bone",
			"minecraft:chicken/visuality:feather", "minecraft:villager/visuality:emerald",
			"minecraft:zombie_villager/visuality:emerald"));

	public static final ArrayList<String> DEFAULT_SHINY_ARMOR = new ArrayList<>(List.of(
			"minecraft:golden_helmet", "minecraft:golden_chestplate",
			"minecraft:golden_leggings", "minecraft:golden_boots",
			"minecraft:diamond_helmet", "minecraft:diamond_chestplate",
			"minecraft:diamond_leggings", "minecraft:diamond_boots"));

	public static final ArrayList<String> DEFAULT_SHINY_BLOCKS = new ArrayList<>(List.of(
			"#minecraft:gold_ores", "#minecraft:diamond_ores", "#minecraft:emerald_ores", "minecraft:amethyst_cluster"));

	public boolean slimeEnabled = true;
	public TextColor slimeColor = TextColor.fromRgb(8978297);
	public boolean chargeEnabled = true;
	public boolean sparkleEnabled = true;
	public boolean soulEnabled = true;

	public WaterCirclesConfigOption waterCircles = new WaterCirclesConfigOption();

	public boolean hitParticlesEnabled = true;
//	public float hitParticlesPer1Damage = 0.5F;
	public ArrayList<String> hitParticleEntries = DEFAULT_HIT_PARTICLES;

	public boolean shinyArmorEnabled = true;
	public ArrayList<String> shinyArmorEntries = DEFAULT_SHINY_ARMOR;

	public boolean shinyBlocksEnabled = true;
	public ArrayList<String> shinyBlockEntries = DEFAULT_SHINY_BLOCKS;

	public static class WaterCirclesConfigOption {
		public int density = 10;
		public int radius = 16;
		public boolean enabled = true;
		public boolean colored = true;
	}
}
