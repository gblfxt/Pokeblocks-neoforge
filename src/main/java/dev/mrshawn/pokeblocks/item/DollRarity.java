package dev.mrshawn.pokeblocks.item;

import net.minecraft.ChatFormatting;

public enum DollRarity {

	NONE("", ChatFormatting.RESET, 5),
	UNCLASSIFIED("Unclassified", ChatFormatting.GRAY, 0),
	COMMON("Common", ChatFormatting.WHITE, 500),
	UNCOMMON("Uncommon", ChatFormatting.GREEN, 300),
	RARE("Rare", ChatFormatting.AQUA, 150),
	EPIC("Epic", ChatFormatting.DARK_PURPLE, 70),
	LEGENDARY("Legendary", ChatFormatting.RED, 30),
	SHINY("Shiny", ChatFormatting.GOLD, 5),
	GIGANTIC("Gigantic", ChatFormatting.LIGHT_PURPLE, 0);

	private final String displayName;
	private final ChatFormatting color;
	private final int weight;

	DollRarity(String displayName, ChatFormatting color, int weight) {
		this.displayName = displayName;
		this.color = color;
		this.weight = weight;
	}

	public String getDisplayName() {
		return displayName;
	}

	public ChatFormatting getColor() {
		return color;
	}

	public int getWeight() {
		return weight;
	}

}
