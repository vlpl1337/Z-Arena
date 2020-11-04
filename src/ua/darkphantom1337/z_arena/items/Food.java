package ua.darkphantom1337.z_arena.items;

import java.util.List;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import ua.darkphantom1337.z_arena.Main;

public class Food {
	
	private ItemStack item;
	private String item_name;
	private List<String> item_lore;
	private Material item_material;
	private Integer item_addhp;
	private Integer item_customdata;
	private Double item_addfood;
	private Main a;
	
	public Food(String item_id) {
		try {
			this.a = Main.class.newInstance();
			this.item_name = a.fooditemsdata.getDisplayName( item_id);
			this.item_lore = a.fooditemsdata.getLore( item_id);
			this.item_material = a.fooditemsdata.getMaterial( item_id);
			this.item_addhp = a.fooditemsdata.getAddHP( item_id);
			this.item_addfood = a.fooditemsdata.getAddFood( item_id);
			this.item_customdata = a.fooditemsdata.getCustomModelData( item_id);
			this.item = this.createItem();
		} catch (Exception e) {
			System.out.println("[Z-Arena] -> Error in creating Food " + item_id );
			e.printStackTrace();
		}
	}
	
	public String getDisplayName() {
		return item_name;
	}
	
	public List<String> getLore() {
		return item_lore;
	}
	
	public Material getMaterial() {
		return item_material;
	}
	
	public Integer getAddHP() {
		return item_addhp;
	}
	
	public Double getAddFood() {
		return item_addfood;
	}
	
	public Integer getCustomModelData() {
		return item_customdata;
	}
	
	public ItemStack getItem() {
		return item;
	}
	
	private ItemStack createItem() {
		ItemStack item = new ItemStack(item_material,1);
		ItemMeta meta = item.getItemMeta();
		meta.setDisplayName(item_name);
		meta.setLore(item_lore);
		meta.setCustomModelData(item_customdata);
		item.setItemMeta(meta);
		return item;
	}
	
}
