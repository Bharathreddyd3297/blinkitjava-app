package com.example.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.test.util.ReflectionTestUtils;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class HomeControllerProductDataTest {

    private HomeController homeController;

    @BeforeEach
    public void setUp() {
        homeController = new HomeController();
    }

    @Test
    public void testGetProductsForFruitsVegetables() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "fruits-vegetables");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(8, products.size()); // Tomato, Onion, Potato, Carrot, Apple, Banana, Orange, Spinach

        // Test first product (Tomato)
        Map<String, Object> tomato = products.get(0);
        assertEquals("Tomato", tomato.get("name"));
        assertEquals("🍅", tomato.get("icon"));
        assertEquals(40, tomato.get("price"));
        assertEquals("kg", tomato.get("unit"));
    }

    @Test
    public void testGetProductsForDairyEggs() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "dairy-eggs");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(6, products.size()); // Milk, Eggs, Cheese, Butter, Yogurt, Paneer

        // Test first product (Milk)
        Map<String, Object> milk = products.get(0);
        assertEquals("Milk", milk.get("name"));
        assertEquals("🥛", milk.get("icon"));
        assertEquals(65, milk.get("price"));
        assertEquals("liter", milk.get("unit"));
    }

    @Test
    public void testGetProductsForBakery() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "bakery");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(6, products.size()); // Bread, Croissant, Muffin, Cake, Cookies, Baguette

        // Test cake product
        Map<String, Object> cake = products.get(3);
        assertEquals("Cake", cake.get("name"));
        assertEquals("🍰", cake.get("icon"));
        assertEquals(350, cake.get("price"));
        assertEquals("500g", cake.get("unit"));
    }

    @Test
    public void testGetProductsForSnacks() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "snacks");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(6, products.size()); // Chips, Chocolate, Popcorn, Nuts, Candy, Biscuits

        // Test chocolate product
        Map<String, Object> chocolate = products.get(1);
        assertEquals("Chocolate", chocolate.get("name"));
        assertEquals("🍫", chocolate.get("icon"));
        assertEquals(50, chocolate.get("price"));
        assertEquals("50g", chocolate.get("unit"));
    }

    @Test
    public void testGetProductsForPersonalCare() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "personal-care");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(6, products.size()); // Shampoo, Soap, Toothpaste, Deodorant, Face Wash, Shaving Cream

        // Test shampoo product
        Map<String, Object> shampoo = products.get(0);
        assertEquals("Shampoo", shampoo.get("name"));
        assertEquals("🧴", shampoo.get("icon"));
        assertEquals(180, shampoo.get("price"));
        assertEquals("200ml", shampoo.get("unit"));
    }

    @Test
    public void testGetProductsForHomeCare() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "home-care");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(6, products.size()); // Detergent, Dish Soap, Floor Cleaner, Toilet Cleaner, Air Freshener, Trash Bags

        // Test detergent product
        Map<String, Object> detergent = products.get(0);
        assertEquals("Detergent", detergent.get("name"));
        assertEquals("🧺", detergent.get("icon"));
        assertEquals(120, detergent.get("price"));
        assertEquals("500g", detergent.get("unit"));
    }

    @Test
    public void testGetProductsForStaples() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "staples");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(6, products.size()); // Rice, Wheat Flour, Sugar, Salt, Oil, Tea

        // Test rice product
        Map<String, Object> rice = products.get(0);
        assertEquals("Rice", rice.get("name"));
        assertEquals("🍚", rice.get("icon"));
        assertEquals(80, rice.get("price"));
        assertEquals("kg", rice.get("unit"));
    }

    @Test
    public void testGetProductsForBeverages() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "beverages");

        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertEquals(6, products.size()); // Coca Cola, Orange Juice, Coffee, Tea Bags, Energy Drink, Mineral Water

        // Test Coca Cola product
        Map<String, Object> cocaCola = products.get(0);
        assertEquals("Coca Cola", cocaCola.get("name"));
        assertEquals("🥤", cocaCola.get("icon"));
        assertEquals(40, cocaCola.get("price"));
        assertEquals("600ml", cocaCola.get("unit"));
    }

    @Test
    public void testGetProductsForInvalidCategory() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("getProductsForCategory", String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> products = (List<Map<String, Object>>) method.invoke(homeController, "invalid-category");

        assertNotNull(products);
        assertTrue(products.isEmpty());
    }

    @Test
    public void testFormatCategoryName() throws Exception {
        Method method = HomeController.class.getDeclaredMethod("formatCategoryName", String.class);
        method.setAccessible(true);

        String result1 = (String) method.invoke(homeController, "fruits-vegetables");
        assertEquals("Fruits Vegetables", result1);

        String result2 = (String) method.invoke(homeController, "dairy-eggs");
        assertEquals("Dairy Eggs", result2);

        String result3 = (String) method.invoke(homeController, "personal-care");
        assertEquals("Personal Care", result3);
    }
}