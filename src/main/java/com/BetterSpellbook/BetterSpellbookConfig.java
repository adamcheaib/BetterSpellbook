package com.BetterSpellbook;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(BetterSpellbookConfig.GROUP)
public interface BetterSpellbookConfig extends Config
{
	String GROUP = "betterSpellbook";

	@ConfigItem(
			keyName = "swap",
			name = "Swap Mode",
			description = "Enables swapping spell positions instead of pushing the spell into the desired position."
	)
	default boolean swapMode()
	{
		return false;
	}
}