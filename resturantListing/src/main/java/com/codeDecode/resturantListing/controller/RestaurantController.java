package com.codeDecode.resturantListing.controller;

import com.codeDecode.resturantListing.dto.RestaurantDto;
import com.codeDecode.resturantListing.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    @Autowired
    RestaurantService restaurantService;

    @GetMapping("/fetchRestaurants")
    public ResponseEntity<List<RestaurantDto>> fetchAllRestaurant() {
        List<RestaurantDto> allRestaurants = restaurantService.findAllRestaurants();

        return new ResponseEntity<>(allRestaurants, HttpStatus.OK);
    }

    @PostMapping("/addRestaurant")
    public ResponseEntity<RestaurantDto> saveRestaurant(@RequestBody RestaurantDto restaurantDto) {
        RestaurantDto restaurantAdded = restaurantService.AddRestaurantInDB(restaurantDto);
        return new ResponseEntity<>(restaurantAdded, HttpStatus.CREATED);
    }

    @GetMapping("fetchById/{id}")
    public ResponseEntity<RestaurantDto> findRestaurantById(@PathVariable Integer id){
        return restaurantService.findRestaurantById(id);
    }
}
