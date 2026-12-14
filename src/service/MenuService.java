
package service;

import model.Category;
import model.MenuItem;
import repository.MenuRepository;

import java.util.ArrayList;

public class MenuService {

    private MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public void addFood(String name, double price, Category category) {

        int id = menuRepository.addItem(name, price, category);

        if (id != -1) {
            System.out.println("Food item added successfully!");
        } else {
            System.out.println("Unable to add food item!");
        }
    }


    public void displayMenu() {

        ArrayList<MenuItem> menu = menuRepository.getAllItems();

        System.out.println("\n========== FOOD MENU ==========");
        for (MenuItem item : menu) {
            if (item.isAvailable()) {
                System.out.println(item);
            }
        }
    }


    public MenuItem findFoodById(int id) {

        return menuRepository.findById(id);
    }


    public void removeFood(int id) {
        MenuItem item = menuRepository.findById(id);

        if (item != null) {
            menuRepository.removeItem(id);
            System.out.println("Food item removed!");

        } else {

            System.out.println("Invalid food ID!");
        }
    }


    public void updatePrice(int id, double price) {

        MenuItem item = menuRepository.findById(id);

        if (item != null) {
            menuRepository.updatePrice(id, price);
            System.out.println("Price updated!");
        } else {

            System.out.println("Food item not found!");
        }
    }

}