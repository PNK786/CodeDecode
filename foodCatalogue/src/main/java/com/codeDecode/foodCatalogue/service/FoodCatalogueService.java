package com.codeDecode.foodCatalogue.service;

import com.codeDecode.foodCatalogue.Mapper.FoodItemMapper;
import com.codeDecode.foodCatalogue.dto.FoodCataloguePage;
import com.codeDecode.foodCatalogue.dto.FoodItemDto;
import com.codeDecode.foodCatalogue.dto.Restaurant;
import com.codeDecode.foodCatalogue.entity.FoodItem;
import com.codeDecode.foodCatalogue.repo.FoodItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class FoodCatalogueService
{
    @Autowired
    private FoodItemRepository foodItemRepo;

    @Autowired
    RestTemplate restTemplate;

    public FoodItemDto addFoodItem(FoodItemDto foodItemDto) {
        FoodItem SavingItem=FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDto);
        FoodItem savedItemDb = foodItemRepo.save(SavingItem);
       FoodItemDto savedDTOItemInDb= FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDto(savedItemDb);
       return savedDTOItemInDb;
    }

    public FoodCataloguePage fetchFoodCataloguePageDetails(Integer restaurantId) {
              List<FoodItem> foodItemList =fetchFoodItemList(restaurantId);
               Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);
              return   createFoodCataloguePage(foodItemList,restaurant);
    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant) {
        FoodCataloguePage foodCataloguePage= new FoodCataloguePage();
        foodCataloguePage.setFoodItemsList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;
    }

    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Integer restaurantId) {
        Restaurant forObject = restTemplate.getForObject("http://RESTAURANT-SERVICE/restaurant/fetchById/" + restaurantId, Restaurant.class);
        return forObject;
    }

    private List<FoodItem> fetchFoodItemList(Integer restaurantId) {
       return foodItemRepo.findByRestaurantId(restaurantId);
    }
}
