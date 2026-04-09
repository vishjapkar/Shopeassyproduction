package com.shopeasy.shopeasy.order;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {

    //get all order for a user - newest first
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);

}
