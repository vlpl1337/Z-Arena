package ua.darkphantom1337.z_arena.items;

import org.bukkit.Material;

import ua.darkphantom1337.z_arena.Main;

public class ItemsManager {

	private Main a;

	public ItemsManager(Main a) {
		this.a = a;
		handleFoodItems();
	}

	public void handleFoodItems() {
		Integer good_food_items = 0, error_food_items = 0;
		a.info("Начинаю обработку предметов типа '§eFOOD§f'");
		for (String item_id : a.fooditemsdata.getEnabledFoodItemsID()) {
			Integer cmd = a.fooditemsdata.getCustomModelData(item_id);
			Boolean correct_mat = false;
			if (a.food_items_id.containsValue(item_id)) {
				a.error("Для предмета '" + item_id + "' уже установлен параметр 'CustomModelData'! Предмет выключен!");
				error_food_items++;
				continue;
			}
			if (a.food_items_id.containsKey(a.fooditemsdata.getCustomModelData(item_id))) {
				a.error("Параметр 'CustomModelData' для предмета " + item_id + "' уже установлен\n для предмета '"
						+ a.food_items_id.get(cmd) + "' и не может быть установлен повторно! Предмет выключен!");
				error_food_items++;
				continue;
			}
			if (a.fooditemsdata.getDisplayName(item_id).equals("")) {
				a.error("Параметр 'DisplayName' для предмета " + item_id + "' не может быть пустым! Предмет выключен!");
				error_food_items++;
				continue;
			}
			if (a.fooditemsdata.getMaterial(item_id).toString().equals("")) {
				a.error("Параметр 'Material' для предмета " + item_id + "' не может быть пустым! Предмет выключен!");
				error_food_items++;
				continue;
			}
			for (Material mat : Material.values())
				if (mat.toString().toUpperCase().equals(a.fooditemsdata.getMaterial(item_id).toString().toUpperCase()))
					correct_mat = true;	
			if (!correct_mat) {
				a.error("Параметр 'Material' для предмета " + item_id + "' указан неверно! Предмет выключен!");
				error_food_items++;
				continue;
			}
			if (a.fooditemsdata.getAddFood(item_id) == 0) {
				a.error("Параметр 'AddFood' для предмета " + item_id + "' не может быть равен 0! Предмет выключен!");
				error_food_items++;
				continue;
			}
			if (a.fooditemsdata.getCustomModelData(item_id) == 0) {
				a.error("Параметр 'CustomModelData' для предмета " + item_id
						+ "' не может быть равен 0! Предмет выключен!");
				error_food_items++;
				continue;
			}
			String dname = a.fooditemsdata.getDisplayName(item_id); 
			a.info("ID:§e" + item_id + "§aName:" + dname + " §aHP/FOOD:§e" 
			+ a.fooditemsdata.getAddHP(item_id) + "/" + a.fooditemsdata.getAddFood(item_id) + "§a CMD:§e" + a.fooditemsdata.getCustomModelData(item_id));
			a.food_items_id.put(a.fooditemsdata.getCustomModelData(item_id), item_id);
			good_food_items++;
		}
		if (error_food_items == 0)
			a.info("Обработка предметов типа '§eFOOD§a' завершена!" + "\n		§f-> §aУспешно обработано §e"
					+ (good_food_items + error_food_items));
		else
			a.info("Обработка предметов типа '§eFOOD§a' завершена!" + "\nОбработано §e"
					+ (good_food_items + error_food_items) + "§a из них ошибочных §e" + error_food_items);
	}

}
