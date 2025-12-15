package com.codeDecode.resturantListing.mapper;

import com.codeDecode.resturantListing.dto.RestaurantDto;
import com.codeDecode.resturantListing.entity.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RestaurantMapper {

    RestaurantMapper INSTANCE= Mappers.getMapper(RestaurantMapper.class);

    Restaurant mapRestaurantDToToRestaurant(RestaurantDto restaurantDto);
    RestaurantDto mapRestaurantToRestaurantDTO(Restaurant restaurant);
}
