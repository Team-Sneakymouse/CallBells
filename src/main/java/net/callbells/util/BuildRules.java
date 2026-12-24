package net.callbells.util;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

import com.sneakyplots.api.SneakyPlotsApi;
import com.sneakyplots.model.Action;

/** SneakyPlots' build rules (an optional dependency) for registering bells. Without SneakyPlots any bell may be registered. */
public class BuildRules {

	/** The registered bell's id in SneakyPlots' rules; don't rename. Ringing a bell is minecraft:bell, which more people may do. */
	private static final NamespacedKey BELL = new NamespacedKey("callbells", "bell");

	/** The player is registering the bell at this spot now. A no shows them SneakyPlots' own feedback. */
	public static boolean registerBell(Player player, Location bell) {
		return !Bukkit.getPluginManager().isPluginEnabled("SneakyPlots") || Rules.interact(player, bell);
	}

	/** Touches SneakyPlots' classes; loaded only once it's known to be there. */
	private static final class Rules {
		static boolean interact(Player player, Location bell) {
			SneakyPlotsApi plots = Bukkit.getServicesManager().load(SneakyPlotsApi.class);
			return plots == null || plots.attempt(player, Action.INTERACT, BELL, bell);
		}
	}

}
