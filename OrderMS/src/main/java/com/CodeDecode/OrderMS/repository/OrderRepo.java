package com.CodeDecode.OrderMS.repository;

import com.CodeDecode.OrderMS.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends MongoRepository<Order,Integer> {
}
