package com.alpha.ABC.Logistics.Service;

import java.util.Optional;

import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logistics.DTO.LoadingDto;
import com.alpha.ABC.Logistics.DTO.OrderDto;
import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.DTO.UnloadingDto;
import com.alpha.ABC.Logistics.Entity.Address;
import com.alpha.ABC.Logistics.Entity.Cargo;
import com.alpha.ABC.Logistics.Entity.Loading;
import com.alpha.ABC.Logistics.Entity.Order;
import com.alpha.ABC.Logistics.Entity.Truck;
import com.alpha.ABC.Logistics.Entity.Unloading;
import com.alpha.ABC.Logistics.Exception.CargoWeightOverloadedException;
import com.alpha.ABC.Logistics.Exception.LoadingAddressNotFoundException;
import com.alpha.ABC.Logistics.Exception.LoadingUnloadingAddressAreSameException;
import com.alpha.ABC.Logistics.Exception.OrderIdNotPresentException;
import com.alpha.ABC.Logistics.Exception.TruckNotFoundException;
import com.alpha.ABC.Logistics.Exception.UnloadingAddressNotFoundException;
import com.alpha.ABC.Logistics.Repository.AddressRepository;
import com.alpha.ABC.Logistics.Repository.OrderRepository;
import com.alpha.ABC.Logistics.Repository.TruckRepository;

@Service
public class OrderService {
	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private AddressRepository addressRepository;
	@Autowired
	private TruckRepository truckrepository;

	public ResponseEntity<ResponseStructure<Order>> placeOrder(OrderDto orderdto) {
		
		Order order = new Order();
		order.setId(orderdto.getId());
		order.setOrderdate(orderdto.getOrderdate());
		
		double cost = 10 * orderdto.getCorgoweight() * orderdto.getCorgocount();
		order.setCost(cost);
		
		Cargo cargo = new Cargo();
		cargo.setId(orderdto.getId());
		cargo.setName(orderdto.getCorgoname());
		cargo.setDescription(orderdto.getDescription());
		cargo.setWeigth(orderdto.getCorgoweight());
		cargo.setCount(orderdto.getCorgocount());
		
		order.setCargo(cargo);
		
		Loading loading = new Loading();
		Optional<Address> addressOptional = addressRepository.findById(orderdto.getloadingAddressId());
		if(!addressOptional.isPresent()) {
			throw new LoadingAddressNotFoundException();
		}
		loading.setAddress(addressOptional.get());
		order.setLoading(loading);
		
		Unloading unloading = new Unloading();
		Optional<Address> unloadingaddressoptional = addressRepository.findById(orderdto.getunloadingAddressId());
		if(!unloadingaddressoptional.isPresent()) {
			throw new UnloadingAddressNotFoundException();
		}
		unloading.setAddress(unloadingaddressoptional.get());
		order.setUnloading(unloading);
		
		Order saveOrder = orderRepository.saveAndFlush(order); // forces ID Generation
		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Order Placed Successfully");
		responseStructure.setData(saveOrder); // now loading / unloading IDs are populated
		return new ResponseEntity<ResponseStructure<Order>>(responseStructure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Order>> updateorder(int orderid, int truckid){
		Order order = orderRepository.findById(orderid).get();
		if(order == null) {
			throw new OrderIdNotPresentException();
		}
		Truck truck = truckrepository.findById(truckid).get();
		if(truck == null) {
			throw new TruckNotFoundException();
		}
		
		double totalOrderWeight = (order.getCargo().getWeigth() * order.getCargo().getCount());
		double truckCapacity = truck.getCapacity();
		System.out.println(totalOrderWeight);
		System.out.println(truckCapacity);
		if(truckCapacity <= totalOrderWeight) {
			order.setCarrier(truck.getCarrier());
			truck.setCapacity(truckCapacity-totalOrderWeight);
			orderRepository.save(order);
			truckrepository.save(truck);
		}else {
			throw new CargoWeightOverloadedException();
		}
		
		ResponseStructure<Order> rs = new ResponseStructure<Order>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Order Updated Successfully");
		rs.setData(order);
		return new ResponseEntity<ResponseStructure<Order>>(rs,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Order>> updateOrderLoadingDriver(int orderid, LoadingDto loadingdto){
		Order order = orderRepository.findById(orderid).get();
		if(order == null) {
			throw new OrderIdNotPresentException();
		}
		order.getLoading().setDate(loadingdto.getDate());
		order.getLoading().setTime(loadingdto.getTime());
		order.setStatus("Pending");
		
		orderRepository.save(order);
		ResponseStructure<Order> rs = new ResponseStructure<Order>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Order Placed..");
		rs.setData(order);
		return new ResponseEntity<ResponseStructure<Order>>(rs,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Order>> updateOrderUnloadingDriver(int orderid, UnloadingDto unloadingdto){
		Order order = orderRepository.findById(orderid).get();
		if(order == null) {
			throw new OrderIdNotPresentException();
		}
		order.getUnloading().setDate(unloadingdto.getDate());
		order.getUnloading().setTime(unloadingdto.getTime());
		order.setStatus("Completed");
		
		orderRepository.save(order);
		ResponseStructure<Order> rs = new ResponseStructure<Order>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Ordered Delivered");
		rs.setData(order);
		return new ResponseEntity<ResponseStructure<Order>>(rs, HttpStatus.OK);
	}
}
