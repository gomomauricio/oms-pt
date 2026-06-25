package com.query.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.query.model.OrderView;

public interface OrderViewRepository extends MongoRepository<OrderView, String> {

}
