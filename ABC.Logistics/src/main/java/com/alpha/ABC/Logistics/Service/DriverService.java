package com.alpha.ABC.Logistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logistics.DTO.DriverDto;
import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.Entity.Carrier;
import com.alpha.ABC.Logistics.Entity.Driver;
import com.alpha.ABC.Logistics.Entity.Truck;
import com.alpha.ABC.Logistics.Exception.CarrierNotFoundException;
import com.alpha.ABC.Logistics.Exception.DriverAlreadyPresentException;
import com.alpha.ABC.Logistics.Exception.DriverNotFoundException;
import com.alpha.ABC.Logistics.Exception.TruckNotFoundException;
import com.alpha.ABC.Logistics.Repository.CarrierRepository;
import com.alpha.ABC.Logistics.Repository.DriverRepository;
import com.alpha.ABC.Logistics.Repository.TruckRepository;

@Service
public class DriverService {
	@Autowired
	DriverRepository driverRepository;
	@Autowired
	TruckRepository truckrepository;
	@Autowired
	CarrierRepository  carrierRepository;

	public ResponseEntity<ResponseStructure<Driver>> saveDriver(DriverDto driverdto) {
		Optional<Driver>driverOptional = driverRepository.findById(driverdto.getId());
		if(driverOptional.isPresent()) {
			throw new DriverAlreadyPresentException();
		}
		
		Driver driver = new Driver();
		driver.setId(driverdto.getId());
		driver.setName(driverdto.getName());
		driver.setContact(driverdto.getContact());
		Carrier carrier = carrierRepository.findById(driverdto.getCarrier()).orElseThrow(()-> new RuntimeException("Carrier not Found with id : "+ 	driverdto.getCarrier()));
		driver.setCarrier(carrier);
		Truck truck = truckrepository.findById(driverdto.getTruck()).orElseThrow(()-> new RuntimeException("Truck not Found With id : "+ driverdto.getTruck()));
		driver.setTruck(truck);
				
		driverRepository.save(driver);
		ResponseStructure<Driver> responseStructure = new ResponseStructure<Driver>();
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Driver saved successfully");
		responseStructure.setData(driver);
		return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Driver>> findDriverById(int id) {
		Optional<Driver> driverOptional = driverRepository.findById(id);
		if(!driverOptional.isPresent()) {
			throw new DriverNotFoundException();
		}
		ResponseStructure<Driver> responseStructure = new ResponseStructure<Driver>();
		responseStructure.setStatuscode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Driver with id "+id+" is found");
		responseStructure.setData(driverOptional.get());
		return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Driver>> deleteDriverById(int id) {
		Optional<Driver> driverOptional = driverRepository.findById(id);
		if(!driverOptional.isPresent()) {
			throw new DriverNotFoundException();
		}
		driverRepository.deleteById(id);
		ResponseStructure<Driver> responseStructure = new ResponseStructure<Driver>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Driver with id "+id+" is deleted");
		responseStructure.setData(driverOptional.get());
		return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Driver>> updateDriver(int driverid , int carrierid, int truckid){
		Optional<Driver> driverOptional = driverRepository.findById(driverid);
		if(!driverOptional.isPresent()) {
			throw new DriverNotFoundException();
		}
		Optional<Truck> truckOptional = truckrepository.findById(truckid);
		if(!truckOptional.isPresent()) {
			throw new TruckNotFoundException();
		}
		Optional<Carrier> carrierOptional = carrierRepository.findById(carrierid);
		if(!carrierOptional.isPresent()) {
			throw new CarrierNotFoundException();
		}
		Driver driver = driverOptional.get();
		Truck truck = truckOptional.get();
		driver.setTruck(truckOptional.get());
		driver.setCarrier(carrierOptional.get());
		truck.setCarrier(carrierOptional.get());
		driverRepository.save(driver);
		truckrepository.save(truck);
		
		ResponseStructure<Driver> rs = new ResponseStructure<Driver>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Driver Updated successfully");
		rs.setData(driver);
		return new ResponseEntity<ResponseStructure<Driver>>(rs,HttpStatus.OK);
	}

}
