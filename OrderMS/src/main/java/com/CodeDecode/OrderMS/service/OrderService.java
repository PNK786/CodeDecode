package com.CodeDecode.OrderMS.service;

import com.CodeDecode.OrderMS.dto.OrderDTO;
import com.CodeDecode.OrderMS.dto.OrderDTOFromFE;
import com.CodeDecode.OrderMS.dto.UserDto;
import com.CodeDecode.OrderMS.entity.Order;
import com.CodeDecode.OrderMS.mapper.OrderMapper;
import com.CodeDecode.OrderMS.repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
    @Autowired
    OrderRepo orderRepo;

    @Autowired
    SequenceGenerator sequenceGenerator;

    @Autowired
    RestTemplate restTemplate;

    public OrderDTO saveOrderInDb(OrderDTOFromFE orderDetails) {
        Integer newOrderId = sequenceGenerator.generateNextOrderId();
        UserDto userDto = fetchUserDetailsFromUserId(orderDetails.getUserId());

        Order orderToBeSaved = new Order(newOrderId, orderDetails.getFoodItemsList(), orderDetails.getRestaurant(), userDto);

        orderRepo.save(orderToBeSaved);
        return OrderMapper.INSTANCE.mapOrderToOrderDTO(orderToBeSaved);
    }

    private UserDto fetchUserDetailsFromUserId(Integer userId) {
        return restTemplate.getForObject("http://USER-SERVICE/user/fetchUserById/" + userId, UserDto.class);
    }
}
