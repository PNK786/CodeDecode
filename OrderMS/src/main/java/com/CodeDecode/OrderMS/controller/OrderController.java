package com.CodeDecode.OrderMS.controller;

import com.CodeDecode.OrderMS.dto.OrderDTO;
import com.CodeDecode.OrderMS.dto.OrderDTOFromFE;
import com.CodeDecode.OrderMS.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController
{
    @Autowired
    OrderService orderService;

    @PostMapping("saveOrder")
    public ResponseEntity<OrderDTO> saveOrder(@RequestBody OrderDTOFromFE orderDetails)
    {
           OrderDTO orderSavedInDB=orderService.saveOrderInDb(orderDetails);
           return new ResponseEntity<>(orderSavedInDB, HttpStatus.CREATED);
    }
}
