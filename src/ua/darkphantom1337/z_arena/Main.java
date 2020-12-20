package ua.darkphantom1337.z_arena;

import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import ua.darkphantom1337.z_arena.files.FoodItemsDataFile;
import ua.darkphantom1337.z_arena.items.ItemsManager;

public class Main extends JavaPlugin {
	
	public FoodItemsDataFile fooditemsdata;
	public HashMap<Integer, String> food_items_id = new HashMap<Integer, String>();
	
	public void onLoad() {
		/* Çàãðóçêà ôàéëîâ */
		fooditemsdata = new FoodItemsDataFile(this);
		new ItemsManager(this);
	}
	
	public void onEnable() {
		
	}
	
	public void onDisable() {
		
	}
	
	public Main getInstance() {
		return this;
	}
	
	public void info(String msg) {
		Bukkit.getConsoleSender().sendMessage("§f[§2Z-Arena§f] [§aINFO§f] -> §a" + msg);
	}
	
	public void warning(String msg) {
		Bukkit.getConsoleSender().sendMessage("§f[§2Z-Arena§f] [§eWARNING§f] -> §e" + msg);
	}
	
	public void error(String msg) {
		Bukkit.getConsoleSender().sendMessage("§f[§2Z-Arena§f] [§cERROR§f] -> §c" + msg);
	}

}
