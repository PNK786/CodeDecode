package com.codeDecode.foodCatalogue.controller;


import com.codeDecode.foodCatalogue.dto.FoodCataloguePage;
import com.codeDecode.foodCatalogue.dto.FoodItemDto;
import com.codeDecode.foodCatalogue.service.FoodCatalogueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/foodCatalogue")
public class FoodCatalogueController
{

    @Autowired
    FoodCatalogueService foodCatalogueService;

    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItemDto> addFoodItem(@RequestBody FoodItemDto foodItemDto){
        FoodItemDto foodItemSaved= foodCatalogueService.addFoodItem(foodItemDto);
        return  new ResponseEntity<>(foodItemSaved, HttpStatus.CREATED);
    }
    @GetMapping("/FetchRestaurantAndFoodItemsById/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> fetchRestaurantDetailsWithFoodMenu(@PathVariable Integer restaurantId)
    {
      FoodCataloguePage foodCataloguePage = foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);
      return new ResponseEntity<>(foodCataloguePage,HttpStatus.OK);
    }
}
