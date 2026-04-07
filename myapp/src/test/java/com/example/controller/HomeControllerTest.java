package com.example.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HomeController.class)
public class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testHomePage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(model().attributeExists("title"))
                .andExpect(model().attributeExists("message"))
                .andExpect(model().attribute("title", "Blinkit - Lightning Fast Grocery Delivery"))
                .andExpect(model().attribute("message", "Get your groceries delivered in under 10 minutes!"));
    }

    @Test
    public void testFruitsVegetablesCategory() throws Exception {
        mockMvc.perform(get("/category/fruits-vegetables"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Fruits Vegetables"));
    }

    @Test
    public void testDairyEggsCategory() throws Exception {
        mockMvc.perform(get("/category/dairy-eggs"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Dairy Eggs"));
    }

    @Test
    public void testBakeryCategory() throws Exception {
        mockMvc.perform(get("/category/bakery"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Bakery"));
    }

    @Test
    public void testSnacksCategory() throws Exception {
        mockMvc.perform(get("/category/snacks"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Snacks"));
    }

    @Test
    public void testPersonalCareCategory() throws Exception {
        mockMvc.perform(get("/category/personal-care"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Personal Care"));
    }

    @Test
    public void testHomeCareCategory() throws Exception {
        mockMvc.perform(get("/category/home-care"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Home Care"));
    }

    @Test
    public void testStaplesCategory() throws Exception {
        mockMvc.perform(get("/category/staples"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Staples"));
    }

    @Test
    public void testBeveragesCategory() throws Exception {
        mockMvc.perform(get("/category/beverages"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"))
                .andExpect(model().attribute("categoryName", "Beverages"));
    }

    @Test
    public void testInvalidCategory() throws Exception {
        mockMvc.perform(get("/category/invalid-category"))
                .andExpect(status().isOk())
                .andExpect(view().name("products"))
                .andExpect(model().attributeExists("categoryName"))
                .andExpect(model().attributeExists("products"));
    }
}