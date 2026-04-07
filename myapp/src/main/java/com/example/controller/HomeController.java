package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Blinkit - Lightning Fast Grocery Delivery");
        model.addAttribute("message", "Get your groceries delivered in under 10 minutes!");
        return "home";
    }

    @GetMapping("/category/{categoryName}")
    public String category(@PathVariable String categoryName, Model model) {
        model.addAttribute("categoryName", formatCategoryName(categoryName));
        model.addAttribute("products", getProductsForCategory(categoryName));
        return "products";
    }

    private String formatCategoryName(String categoryName) {
        return Arrays.stream(categoryName.split("-"))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1))
                .reduce((a, b) -> a + " " + b)
                .orElse(categoryName);
    }

    private List<Map<String, Object>> getProductsForCategory(String categoryName) {
        switch (categoryName.toLowerCase()) {
            case "fruits-vegetables":
                return Arrays.asList(
                    Map.of("name", "Tomato", "icon", "🍅", "price", 40, "unit", "kg"),
                    Map.of("name", "Onion", "icon", "🧅", "price", 30, "unit", "kg"),
                    Map.of("name", "Potato", "icon", "🥔", "price", 25, "unit", "kg"),
                    Map.of("name", "Carrot", "icon", "🥕", "price", 50, "unit", "kg"),
                    Map.of("name", "Apple", "icon", "🍎", "price", 120, "unit", "kg"),
                    Map.of("name", "Banana", "icon", "🍌", "price", 60, "unit", "dozen"),
                    Map.of("name", "Orange", "icon", "🍊", "price", 80, "unit", "kg"),
                    Map.of("name", "Spinach", "icon", "🥬", "price", 20, "unit", "bunch")
                );
            case "dairy-eggs":
                return Arrays.asList(
                    Map.of("name", "Milk", "icon", "🥛", "price", 65, "unit", "liter"),
                    Map.of("name", "Eggs", "icon", "🥚", "price", 70, "unit", "dozen"),
                    Map.of("name", "Cheese", "icon", "🧀", "price", 150, "unit", "200g"),
                    Map.of("name", "Butter", "icon", "🧈", "price", 120, "unit", "100g"),
                    Map.of("name", "Yogurt", "icon", "🥛", "price", 25, "unit", "100g"),
                    Map.of("name", "Paneer", "icon", "🧀", "price", 180, "unit", "200g")
                );
            case "bakery":
                return Arrays.asList(
                    Map.of("name", "Bread", "icon", "🍞", "price", 35, "unit", "loaf"),
                    Map.of("name", "Croissant", "icon", "🥐", "price", 45, "unit", "piece"),
                    Map.of("name", "Muffin", "icon", "🧁", "price", 25, "unit", "piece"),
                    Map.of("name", "Cake", "icon", "🍰", "price", 350, "unit", "500g"),
                    Map.of("name", "Cookies", "icon", "🍪", "price", 80, "unit", "200g"),
                    Map.of("name", "Baguette", "icon", "🥖", "price", 55, "unit", "piece")
                );
            case "snacks":
                return Arrays.asList(
                    Map.of("name", "Chips", "icon", "🍟", "price", 20, "unit", "50g"),
                    Map.of("name", "Chocolate", "icon", "🍫", "price", 50, "unit", "50g"),
                    Map.of("name", "Popcorn", "icon", "🍿", "price", 30, "unit", "100g"),
                    Map.of("name", "Nuts", "icon", "🥜", "price", 120, "unit", "100g"),
                    Map.of("name", "Candy", "icon", "🍬", "price", 15, "unit", "50g"),
                    Map.of("name", "Biscuits", "icon", "🍪", "price", 25, "unit", "100g")
                );
            case "personal-care":
                return Arrays.asList(
                    Map.of("name", "Shampoo", "icon", "🧴", "price", 180, "unit", "200ml"),
                    Map.of("name", "Soap", "icon", "🧼", "price", 35, "unit", "bar"),
                    Map.of("name", "Toothpaste", "icon", "🧴", "price", 65, "unit", "100g"),
                    Map.of("name", "Deodorant", "icon", "🧴", "price", 120, "unit", "150ml"),
                    Map.of("name", "Face Wash", "icon", "🧴", "price", 150, "unit", "100ml"),
                    Map.of("name", "Shaving Cream", "icon", "🧴", "price", 85, "unit", "100g")
                );
            case "home-care":
                return Arrays.asList(
                    Map.of("name", "Detergent", "icon", "🧺", "price", 120, "unit", "500g"),
                    Map.of("name", "Dish Soap", "icon", "🍽️", "price", 45, "unit", "250ml"),
                    Map.of("name", "Floor Cleaner", "icon", "🧽", "price", 95, "unit", "500ml"),
                    Map.of("name", "Toilet Cleaner", "icon", "🚽", "price", 65, "unit", "500ml"),
                    Map.of("name", "Air Freshener", "icon", "🌬️", "price", 85, "unit", "200ml"),
                    Map.of("name", "Trash Bags", "icon", "🗑️", "price", 40, "unit", "pack")
                );
            case "staples":
                return Arrays.asList(
                    Map.of("name", "Rice", "icon", "🍚", "price", 80, "unit", "kg"),
                    Map.of("name", "Wheat Flour", "icon", "🌾", "price", 45, "unit", "kg"),
                    Map.of("name", "Sugar", "icon", "🧂", "price", 50, "unit", "kg"),
                    Map.of("name", "Salt", "icon", "🧂", "price", 15, "unit", "kg"),
                    Map.of("name", "Oil", "icon", "🫒", "price", 180, "unit", "liter"),
                    Map.of("name", "Tea", "icon", "☕", "price", 120, "unit", "100g")
                );
            case "beverages":
                return Arrays.asList(
                    Map.of("name", "Coca Cola", "icon", "🥤", "price", 40, "unit", "600ml"),
                    Map.of("name", "Orange Juice", "icon", "🧃", "price", 60, "unit", "500ml"),
                    Map.of("name", "Coffee", "icon", "☕", "price", 250, "unit", "100g"),
                    Map.of("name", "Tea Bags", "icon", "☕", "price", 35, "unit", "25 bags"),
                    Map.of("name", "Energy Drink", "icon", "🥤", "price", 85, "unit", "250ml"),
                    Map.of("name", "Mineral Water", "icon", "🥤", "price", 20, "unit", "1L")
                );
            default:
                return Arrays.asList();
        }
    }
}