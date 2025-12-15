package com.codeDecode.resturantListing.service;

import com.codeDecode.resturantListing.dto.RestaurantDto;
import com.codeDecode.resturantListing.entity.Restaurant;
import com.codeDecode.resturantListing.mapper.RestaurantMapper;
import com.codeDecode.resturantListing.repo.RestaurantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepo restaurantRepo;

    public List<RestaurantDto> findAllRestaurants() {

      List<Restaurant> restaurants =restaurantRepo.findAll();
      List<RestaurantDto>restaurantDtoList=restaurants.stream()
              .map(restaurant -> RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDTO
                      (restaurant)).collect(Collectors.toList());
      return restaurantDtoList;
    }

    public RestaurantDto AddRestaurantInDB(RestaurantDto restaurantDto) {
       Restaurant saveRestaurant=restaurantRepo.save(RestaurantMapper.INSTANCE.mapRestaurantDToToRestaurant(restaurantDto));
       return RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDTO(saveRestaurant);
    }

    public ResponseEntity<RestaurantDto> findRestaurantById(Integer id) {
        Optional<Restaurant> restaurants =restaurantRepo.findById(id);
        return restaurants.map(restaurant -> new ResponseEntity<>(RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDTO(restaurant),
                        HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));

    }
}
