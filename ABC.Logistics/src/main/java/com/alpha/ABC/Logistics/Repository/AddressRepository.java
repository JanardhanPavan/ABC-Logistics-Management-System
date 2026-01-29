package com.alpha.ABC.Logistics.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.ABC.Logistics.Entity.Address;
@Repository
public interface AddressRepository extends JpaRepository<Address, Integer>{
	
}
