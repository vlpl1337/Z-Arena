package ua.darkphantom1337.z_arena.files;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import ua.darkphantom1337.z_arena.Main;

public class FoodItemsDataFile {

	private FileConfiguration filecfg;
	private Main plugin;
	private File file;

	public FoodItemsDataFile(Main plugin) {
		this.plugin = plugin;
		setupFoodItemDataFile();
		if (getFoodItemDataFile().isSet("Z-Arena"))
			saveFoodItemDataFile();
		else
			firstFill();
	}

	private void setupFoodItemDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "food-items-data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getFoodItemDataFile() {
		return filecfg;
	}

	public void saveFoodItemDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadFoodItemDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getFoodItemDataFile().set("Z-Arena", "File: food-items-data.yml || Author: DarkPhantom1337");
		getFoodItemDataFile().set("EnabledFoodItems",
				Arrays.asList(new String[] { "Apple", "RottenApple", "Banana", "RottenBanana", "RawChicken",
						"CookedChicken", "RawMutton", "CookedMutton", "BerryBar", "AppleBar", "RawFish", "CookedFish",
						"Cereals", "Potato", "CookedPotato", "PoisonPotato", "Pie", "Pizza", "Carrot", "AccentoSweets",
						"CannedFish", "CannedBobs", "CannedFructs", "CannedMeat", "CannedAnanas", "CannedPeas" }));
		// --- ITEM APPLE
		getFoodItemDataFile().set("Apple.DisplayName", "§eЯблоко");
		getFoodItemDataFile().set("Apple.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать :-)" }));
		getFoodItemDataFile().set("Apple.Material", "APPLE");
		getFoodItemDataFile().set("Apple.AddHP", 1200);
		getFoodItemDataFile().set("Apple.AddFood", 1.5);
		getFoodItemDataFile().set("Apple.CustomModelData", 133701);
		// --- ITEM ROTTEN APPLE
		getFoodItemDataFile().set("RottenApple.DisplayName", "§eТухлое яблоко");
		getFoodItemDataFile().set("RottenApple.Lore", Arrays.asList(
				new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)", "§7Яблоко протухло, оно может тебя отравить!" }));
		getFoodItemDataFile().set("RottenApple.Material", "APPLE");
		getFoodItemDataFile().set("RottenApple.AddHP", 350);
		getFoodItemDataFile().set("RottenApple.AddFood", 0.5);
		getFoodItemDataFile().set("RottenApple.PoisonChance", 20);
		getFoodItemDataFile().set("RottenApple.CustomModelData", 133702);
		// --- ITEM BANANA
		getFoodItemDataFile().set("Banana.DisplayName", "§eБанан");
		getFoodItemDataFile().set("Banana.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("Banana.Material", "APPLE");
		getFoodItemDataFile().set("Banana.AddHP", 400);
		getFoodItemDataFile().set("Banana.AddFood", 0.5);
		getFoodItemDataFile().set("Banana.CustomModelData", 133703);
		// --- ITEM ROTTEN BANANA
		getFoodItemDataFile().set("RottenBanana.DisplayName", "§eТухлый банан");
		getFoodItemDataFile().set("RottenBanana.Lore", Arrays.asList(
				new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)", "§7Банан протух, он может тебя отравить!" }));
		getFoodItemDataFile().set("RottenBanana.Material", "APPLE");
		getFoodItemDataFile().set("RottenBanana.AddHP", 100);
		getFoodItemDataFile().set("RottenBanana.AddFood", 0.2);
		getFoodItemDataFile().set("RottenBanana.PoisonChance", 20);
		getFoodItemDataFile().set("RottenBanana.CustomModelData", 133704);
		// --- ITEM RAW CHICKEN
		getFoodItemDataFile().set("RawChicken.DisplayName", "§eСырая курятина");
		getFoodItemDataFile().set("RawChicken.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("RawChicken.Material", "RAW_CHICKEN");
		getFoodItemDataFile().set("RawChicken.AddHP", 400);
		getFoodItemDataFile().set("RawChicken.AddFood", 0.5);
		getFoodItemDataFile().set("RawChicken.PoisonChance", 20);
		getFoodItemDataFile().set("RawChicken.CustomModelData", 133705);
		// --- ITEM COOKED CHICKEN
		getFoodItemDataFile().set("CookedChicken.DisplayName", "§eЖареная курятина");
		getFoodItemDataFile().set("CookedChicken.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CookedChicken.Material", "COOKED_CHICKEN");
		getFoodItemDataFile().set("CookedChicken.AddHP", 2000);
		getFoodItemDataFile().set("CookedChicken.AddFood", 2.2);
		getFoodItemDataFile().set("CookedChicken.CustomModelData", 133706);
		// --- ITEM RAW MUTTON
		getFoodItemDataFile().set("RawMutton.DisplayName", "§eСырая баранина");
		getFoodItemDataFile().set("RawMutton.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("RawMutton.Material", "MUTTON");
		getFoodItemDataFile().set("RawMutton.AddHP", 350);
		getFoodItemDataFile().set("RawMutton.AddFood", 0.5);
		getFoodItemDataFile().set("RawMutton.PoisonChance", 20);
		getFoodItemDataFile().set("RawMutton.CustomModelData", 133707);
		// --- ITEM COOKED MUTTON
		getFoodItemDataFile().set("CookedMutton.DisplayName", "§eЖареная баранина");
		getFoodItemDataFile().set("CookedMutton.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CookedMutton.Material", "COOKED_MUTTON");
		getFoodItemDataFile().set("CookedMutton.AddHP", 1500);
		getFoodItemDataFile().set("CookedMutton.AddFood", 2.1);
		getFoodItemDataFile().set("CookedMutton.CustomModelData", 133708);
		// --- ITEM BERRRY BAR
		getFoodItemDataFile().set("BerryBar.DisplayName", "§eЯгодный батончик");
		getFoodItemDataFile().set("BerryBar.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("BerryBar.Material", "MUSHROOM_SOUP");
		getFoodItemDataFile().set("BerryBar.AddHP", 700);
		getFoodItemDataFile().set("BerryBar.AddFood", 1.1);
		getFoodItemDataFile().set("BerryBar.CustomModelData", 133709);
		// --- ITEM APPLE BAR
		getFoodItemDataFile().set("AppleBar.DisplayName", "§eЯблочный батончик");
		getFoodItemDataFile().set("AppleBar.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("AppleBar.Material", "MUSHROOM_SOUP");
		getFoodItemDataFile().set("AppleBar.AddHP", 1000);
		getFoodItemDataFile().set("AppleBar.AddFood", 1.0);
		getFoodItemDataFile().set("AppleBar.CustomModelData", 133710);
		// --- ITEM RAW FISH
		getFoodItemDataFile().set("RawFish.DisplayName", "§eСырая рыба");
		getFoodItemDataFile().set("RawFish.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("RawFish.Material", "RAW_FISH");
		getFoodItemDataFile().set("RawFish.AddHP", 600);
		getFoodItemDataFile().set("RawFish.AddFood", 0.5);
		getFoodItemDataFile().set("RawFish.PoisonChance", 5);
		getFoodItemDataFile().set("RawFish.CustomModelData", 133711);
		// --- ITEM COOKED FISH
		getFoodItemDataFile().set("CookedFish.DisplayName", "§eЖареная рыба");
		getFoodItemDataFile().set("CookedFish.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CookedFish.Material", "COOKED_FISH");
		getFoodItemDataFile().set("CookedFish.AddHP", 1500);
		getFoodItemDataFile().set("CookedFish.AddFood", 1.8);
		getFoodItemDataFile().set("CookedFish.CustomModelData", 133712);
		// --- ITEM Cereals
		getFoodItemDataFile().set("Cereals.DisplayName", "§eХлопья");
		getFoodItemDataFile().set("Cereals.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("Cereals.Material", "MUSHROOM_SOUP");
		getFoodItemDataFile().set("Cereals.AddHP", 800);
		getFoodItemDataFile().set("Cereals.AddFood", 1.4);
		getFoodItemDataFile().set("Cereals.CustomModelData", 133713);
		// --- ITEM POTATO
		getFoodItemDataFile().set("Potato.DisplayName", "§eСырая картошка");
		getFoodItemDataFile().set("Potato.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("Potato.Material", "POTATO");
		getFoodItemDataFile().set("Potato.AddHP", 700);
		getFoodItemDataFile().set("Potato.AddFood", 0.8);
		getFoodItemDataFile().set("Potato.CustomModelData", 133714);
		// --- ITEM BAKED POTATO
		getFoodItemDataFile().set("CookedPotato.DisplayName", "§eЖареная картошка");
		getFoodItemDataFile().set("CookedPotato.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CookedPotato.Material", "BAKED_POTATO");
		getFoodItemDataFile().set("CookedPotato.AddHP", 1500);
		getFoodItemDataFile().set("CookedPotato.AddFood", 2.2);
		getFoodItemDataFile().set("CookedPotato.CustomModelData", 133715);
		// --- ITEM POISON POTATO
		getFoodItemDataFile().set("PoisonPotato.DisplayName", "§eОтравленная картошка");
		getFoodItemDataFile().set("PoisonPotato.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("PoisonPotato.Material", "POISONOUS_POTATO");
		getFoodItemDataFile().set("PoisonPotato.AddHP", 100);
		getFoodItemDataFile().set("PoisonPotato.AddFood", 0.2);
		getFoodItemDataFile().set("PoisonPotato.PoisonChance", 30);
		getFoodItemDataFile().set("PoisonPotato.CustomModelData", 133716);
		// --- ITEM PIE
		getFoodItemDataFile().set("Pie.DisplayName", "§eПирог");
		getFoodItemDataFile().set("Pie.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("Pie.Material", "PUMPKIN_PIE");
		getFoodItemDataFile().set("Pie.AddHP", 2800);
		getFoodItemDataFile().set("Pie.AddFood", 4.0);
		getFoodItemDataFile().set("Pie.CustomModelData", 133717);
		// --- ITEM PIZZA
		getFoodItemDataFile().set("Pizza.DisplayName", "§eПицца");
		getFoodItemDataFile().set("Pizza.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("Pizza.Material", "PUMPKIN_PIE");
		getFoodItemDataFile().set("Pizza.AddHP", 1500);
		getFoodItemDataFile().set("Pizza.AddFood", 2.0);
		getFoodItemDataFile().set("Pizza.CustomModelData", 133718);
		// --- ITEM CARROT
		getFoodItemDataFile().set("Carrot.DisplayName", "§eМорковь");
		getFoodItemDataFile().set("Carrot.Lore", Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("Carrot.Material", "CARROT");
		getFoodItemDataFile().set("Carrot.AddHP", 400);
		getFoodItemDataFile().set("Carrot.AddFood", 1.0);
		getFoodItemDataFile().set("Carrot.CustomModelData", 133719);
		// --- ITEM AccentoSweets
		getFoodItemDataFile().set("AccentoSweets.DisplayName", "§eКонфетки Accento");
		getFoodItemDataFile().set("AccentoSweets.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("AccentoSweets.Material", "MUSHROOM_SOUP");
		getFoodItemDataFile().set("AccentoSweets.AddHP", 1500);
		getFoodItemDataFile().set("AccentoSweets.AddFood", 2.0);
		getFoodItemDataFile().set("AccentoSweets.CustomModelData", 133720);
		// --- ITEM CannedFish
		getFoodItemDataFile().set("CannedFish.DisplayName", "§eРыбная консерва");
		getFoodItemDataFile().set("CannedFish.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CannedFish.Material", "COOKED_CHICKEN");
		getFoodItemDataFile().set("CannedFish.AddHP", 2500);
		getFoodItemDataFile().set("CannedFish.AddFood", 3.0);
		getFoodItemDataFile().set("CannedFish.CustomModelData", 133721);
		// --- ITEM CannedBobs
		getFoodItemDataFile().set("CannedBobs.DisplayName", "§eКонсервированные бобы");
		getFoodItemDataFile().set("CannedBobs.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CannedBobs.Material", "COOKED_CHICKEN");
		getFoodItemDataFile().set("CannedBobs.AddHP", 3000);
		getFoodItemDataFile().set("CannedBobs.AddFood", 4.0);
		getFoodItemDataFile().set("CannedBobs.CustomModelData", 133722);
		// --- ITEM CannedFructs
		getFoodItemDataFile().set("CannedFructs.DisplayName", "§eКонсервированные фрукты");
		getFoodItemDataFile().set("CannedFructs.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CannedFructs.Material", "COOKED_CHICKEN");
		getFoodItemDataFile().set("CannedFructs.AddHP", 3100);
		getFoodItemDataFile().set("CannedFructs.AddFood", 4.0);
		getFoodItemDataFile().set("CannedFructs.CustomModelData", 133723);
		// --- ITEM CannedMeat
		getFoodItemDataFile().set("CannedMeat.DisplayName", "§eКонсервированно мясо");
		getFoodItemDataFile().set("CannedMeat.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CannedMeat.Material", "COOKED_CHICKEN");
		getFoodItemDataFile().set("CannedMeat.AddHP", 4000);
		getFoodItemDataFile().set("CannedMeat.AddFood", 4.0);
		getFoodItemDataFile().set("CannedMeat.CustomModelData", 133724);
		// --- ITEM CannedAnanas
		getFoodItemDataFile().set("CannedAnanas.DisplayName", "§eКонсервированный ананас");
		getFoodItemDataFile().set("CannedAnanas.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CannedAnanas.Material", "COOKED_CHICKEN");
		getFoodItemDataFile().set("CannedAnanas.AddHP", 2500);
		getFoodItemDataFile().set("CannedAnanas.AddFood", 2.0);
		getFoodItemDataFile().set("CannedAnanas.CustomModelData", 133725);
		// --- ITEM CannedPeas
		getFoodItemDataFile().set("CannedPeas.DisplayName", "§eКонсервированный горох");
		getFoodItemDataFile().set("CannedPeas.Lore",
				Arrays.asList(new String[] { "", "§7Зажми ПКМ чтобы скушать  :-)" }));
		getFoodItemDataFile().set("CannedPeas.Material", "COOKED_CHICKEN");
		getFoodItemDataFile().set("CannedPeas.AddHP", 2500);
		getFoodItemDataFile().set("CannedPeas.AddFood", 2.0);
		getFoodItemDataFile().set("CannedPeas.CustomModelData", 133726);
		saveFoodItemDataFile();
	}

	public String getDisplayName(String item_id) {
		return getFoodItemDataFile().getString(item_id + ".DisplayName");
	}

	public List<String> getLore(String item_id) {
		return getFoodItemDataFile().getStringList(item_id + ".Lore");
	}

	public Material getMaterial(String item_id) {
		return Material.valueOf(getFoodItemDataFile().getString(item_id + ".Material"));
	}

	public Integer getAddHP(String item_id) {
		return getFoodItemDataFile().getInt(item_id + ".AddHP");
	}

	public Double getAddFood(String item_id) {
		return getFoodItemDataFile().getDouble(item_id + ".AddFood");
	}

	public Integer getCustomModelData(String item_id) {
		return getFoodItemDataFile().getInt(item_id + ".CustomModelData");
	}

	public Boolean isPoison(String item_id) {
		return getFoodItemDataFile().isSet(item_id + ".PoisonChance");
	}
	
	public Integer getPoisonChance(String item_id) {
		return getFoodItemDataFile().getInt(item_id + ".PoisonChance");
	}
	
	public List<String> getEnabledFoodItemsID(){
		return getFoodItemDataFile().getStringList("EnabledFoodItems");
	}
}
