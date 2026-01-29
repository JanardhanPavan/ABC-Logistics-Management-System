package com.alpha.ABC.Logistics.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.ABC.Logistics.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{

}
