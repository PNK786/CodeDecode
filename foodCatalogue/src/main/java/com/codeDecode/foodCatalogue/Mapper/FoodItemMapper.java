package com.codeDecode.foodCatalogue.Mapper;

import com.codeDecode.foodCatalogue.dto.FoodItemDto;
import com.codeDecode.foodCatalogue.entity.FoodItem;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public interface FoodItemMapper
{
    FoodItemMapper INSTANCE = Mappers.getMapper(FoodItemMapper.class);

    FoodItem mapFoodItemDTOToFoodItem(FoodItemDto foodItemDto);
    FoodItemDto mapFoodItemToFoodItemDto(FoodItem foodItem);

//    public  class FoodItemMapper {
//
//        // DTO → Entity
//        public static FoodItem mapFoodItemDTOToFoodItem(FoodItemDto dto) {
//            FoodItem entity = new FoodItem();
//
//            entity.setId(dto.getId());
//            entity.setItemName(dto.getItemName());
//            entity.setItemDescription(dto.getItemDescription());
//            entity.setVeg(dto.isVeg());
//            entity.setPrice(dto.getPrice());
//            entity.setRestaurantId(dto.getRestaurantId());
//            entity.setQuantity(dto.getQuantity());
//
//            return entity;
//        }
//
//
//        // Entity → DTO
//        public static FoodItemDto mapFoodItemToFoodItemDto(FoodItem entity) {
//            FoodItemDto dto = new FoodItemDto();
//
//            dto.setId(entity.getId());
//            dto.setItemName(entity.getItemName());
//            dto.setItemDescription(entity.getItemDescription());
//            dto.setVeg(entity.isVeg());
//            dto.setPrice(entity.getPrice());
//            dto.setRestaurantId(entity.getRestaurantId());
//            dto.setQuantity(entity.getQuantity());
//
//            return dto;
//        }

}
