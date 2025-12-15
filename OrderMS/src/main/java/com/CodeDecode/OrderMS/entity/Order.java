package com.CodeDecode.OrderMS.entity;

import com.CodeDecode.OrderMS.dto.FoodItemsDTO;
import com.CodeDecode.OrderMS.dto.Restaurant;
import com.CodeDecode.OrderMS.dto.UserDto;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@Document("order")
public class Order {
    private Integer orderId;
    private List<FoodItemsDTO> foodItemsDTOS;
    private Restaurant restaurant;
    private UserDto userDto;

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public List<FoodItemsDTO> getFoodItemsDTOS() {
        return foodItemsDTOS;
    }

    public void setFoodItemsDTOS(List<FoodItemsDTO> foodItemsDTOS) {
        this.foodItemsDTOS = foodItemsDTOS;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDto(UserDto userDto) {
        this.userDto = userDto;
    }

    public Order(Integer orderId, List<FoodItemsDTO> foodItemsDTOS, Restaurant restaurant, UserDto userDto) {
        this.orderId = orderId;
        this.foodItemsDTOS = foodItemsDTOS;
        this.restaurant = restaurant;
        this.userDto = userDto;
    }

    public Order() {
    }
}
