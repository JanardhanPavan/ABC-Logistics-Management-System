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

import com.alpha.ABC.Logistics.DTO.LoadingDto;
import com.alpha.ABC.Logistics.DTO.OrderDto;
import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.DTO.UnloadingDto;
import com.alpha.ABC.Logistics.Entity.Driver;
import com.alpha.ABC.Logistics.Entity.Order;
import com.alpha.ABC.Logistics.Service.AddressService;
import com.alpha.ABC.Logistics.Service.CarrierService;
import com.alpha.ABC.Logistics.Service.DriverService;
import com.alpha.ABC.Logistics.Service.OrderService;
import com.alpha.ABC.Logistics.Service.TruckService;

@RestController
@RequestMapping("/user")
public class UserController {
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
	
	@PostMapping("/PlaceOrder")
	public ResponseEntity<ResponseStructure<Order>> placeOrder(@RequestBody OrderDto orderdto){
		return orderService.placeOrder(orderdto);
	}
	
	@GetMapping("/updateDriver/{driverid}/assignCarrier/{carrierid}/assignTruck/{truckid}")
	public ResponseEntity<ResponseStructure<Driver>> updateDriver(@PathVariable int driverid, @PathVariable int carrierid, @PathVariable int truckid){
		return driverService.updateDriver(driverid, carrierid, truckid);
	}
	
	@GetMapping("/updateOrder/{orderid}/assignCarrier/{truckid}")
	public ResponseEntity<ResponseStructure<Order>> updateOrder(@PathVariable int orderid, @PathVariable int truckid){
		return orderService.updateorder(orderid, truckid);
	}
	@PutMapping("/updateOrder/{orderid}/UpdateLoading")
	public ResponseEntity<ResponseStructure<Order>> updateOrderUpdateLoading(@PathVariable int orderid, @RequestBody LoadingDto loadingdto){
		return orderService.updateOrderLoadingDriver(orderid, loadingdto);
	}
	
	@PutMapping("/UpdateOrder/{orderid}/UpdateUnLoading")
	public ResponseEntity<ResponseStructure<Order>> UpdateOrderUpdateUnloading(@PathVariable int orderid, @RequestBody UnloadingDto unloadingdto){
		return orderService.updateOrderUnloadingDriver(orderid, unloadingdto);
	}
}
