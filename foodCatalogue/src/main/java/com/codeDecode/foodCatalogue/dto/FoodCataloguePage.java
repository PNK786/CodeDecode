package com.codeDecode.foodCatalogue.dto;

import com.codeDecode.foodCatalogue.entity.FoodItem;


import java.util.List;


public class FoodCataloguePage
{
    private List<FoodItem> foodItemsList;
    private Restaurant restaurant;

    public List<FoodItem> getFoodItemsList() {
        return foodItemsList;
    }

    public void setFoodItemsList(List<FoodItem> foodItemsList) {
        this.foodItemsList = foodItemsList;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public FoodCataloguePage(List<FoodItem> foodItemsList, Restaurant restaurant) {
        this.foodItemsList = foodItemsList;
        this.restaurant = restaurant;
    }

    public FoodCataloguePage() {
    }

    @Override
    public String toString() {
        return "FoodCataloguePage{" +
                "foodItemsList=" + foodItemsList +
                ", restaurant=" + restaurant +
                '}';
    }
}
