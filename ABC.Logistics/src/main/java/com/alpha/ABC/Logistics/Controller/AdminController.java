package com.alpha.ABC.Logistics.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logistics.DTO.DriverDto;
import com.alpha.ABC.Logistics.DTO.LoadingDto;
import com.alpha.ABC.Logistics.DTO.OrderDto;
import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.DTO.TruckDto;
import com.alpha.ABC.Logistics.DTO.UnloadingDto;
import com.alpha.ABC.Logistics.Entity.Address;
import com.alpha.ABC.Logistics.Entity.Carrier;
import com.alpha.ABC.Logistics.Entity.Driver;
import com.alpha.ABC.Logistics.Entity.Order;
import com.alpha.ABC.Logistics.Entity.Truck;
import com.alpha.ABC.Logistics.Service.AddressService;
import com.alpha.ABC.Logistics.Service.CarrierService;
import com.alpha.ABC.Logistics.Service.DriverService;
import com.alpha.ABC.Logistics.Service.OrderService;
import com.alpha.ABC.Logistics.Service.TruckService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	AddressService addressService;
	@Autowired
	CarrierService carrierService;
	@Autowired
	DriverService driverService;
	@Autowired
	TruckService truckService;
	@Autowired
	OrderService orderService;
	
	@PostMapping("/SaveAddress")
	public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody Address address){
		return addressService.saveAddress(address);
	}
	@GetMapping("/findAddressById/{id}")
	public ResponseEntity<ResponseStructure<Address>> findAddressById(@PathVariable int id){
		return addressService.findAddressById(id);
	}
	@GetMapping("/deleteAddressById/{id}")
	public ResponseEntity<ResponseStructure<Address>> deleteAddressById(@PathVariable int id){
		return addressService.deleteAddressById(id);
	}
//	---------------------------------------------------------------------
	@PostMapping("/saveCarrier")
	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier(@RequestBody Carrier carrier){
		return carrierService.saveCarrier(carrier);
	}
	@GetMapping("/findCarrierById/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> findCarrierById(@PathVariable int id){
		return carrierService.findCarrierById(id);
	}
	@GetMapping("/deleteCarrierById/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> deleteCarrierById(@PathVariable int id){
		return carrierService.deleteCarrierById(id);
	}
//	---------------------------------------------------------------------
	@PostMapping("/saveTruck")
	public ResponseEntity<ResponseStructure<Truck>> saveTruck(@RequestBody TruckDto truckdto){
		return truckService.saveTruck(truckdto);
	}
	@GetMapping("/findTruckById/{id}")
	public ResponseEntity<ResponseStructure<Truck>> findTruckById(@PathVariable int id){
		return truckService.findTruckById(id);
	}
	@GetMapping("/deleteTruckById/{id}")
	public ResponseEntity<ResponseStructure<Truck>> deleteTruckById(@PathVariable int id){
		return truckService.deleteTruckById(id);
	}
//	---------------------------------------------------------------------
	@PostMapping("/saveDriver")
	public ResponseEntity<ResponseStructure<Driver>> saveDriver(@RequestBody DriverDto driverdto){
		return driverService.saveDriver(driverdto);
	}
	@GetMapping("/findDriverById/{id}")
	public ResponseEntity<ResponseStructure<Driver>> findDriverById(@PathVariable int id){
		return driverService.findDriverById(id);
	}
	@GetMapping("/deleteDriverById/{id}")
	public ResponseEntity<ResponseStructure<Driver>> deleteDriverById(@PathVariable int id){
		return driverService.deleteDriverById(id);
	}
	
//--------------------------------------------------------------------------
	
	
}






















