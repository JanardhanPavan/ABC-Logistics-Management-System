package com.alpha.ABC.Logistics.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.ABC.Logistics.Entity.Driver;
@Repository
public interface DriverRepository extends JpaRepository<Driver, Integer>{

}
