package ua.darkphantom1337.z_arena;

import org.bukkit.plugin.java.JavaPlugin;

import ua.darkphantom1337.z_arena.files.FoodItemsDataFile;

public class Main extends JavaPlugin {
	
	public FoodItemsDataFile fooditemsdata;
	
	public void onLoad() {
		/* Загрузка файлов */
		fooditemsdata = new FoodItemsDataFile(this);
	}
	
	public void onEnable() {
		
	}
	
	public void onDisable() {
		
	}
	
	public Main getInstance() {
		return this;
	}

}
