package com.alpha.ABC.Logistics.Exception;

import java.security.interfaces.RSAKey;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.Entity.Order;

@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(AddressIsAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> AddressIsAlreadyPresentException(AddressIsAlreadyPresentException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Address is Already Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure, HttpStatus.ALREADY_REPORTED);
	}
	
	@ExceptionHandler(AddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> AddressNotFoundException(AddressNotFoundException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Address is Not Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(CarrierIsAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> CarrierIsAlreadyPresentException(CarrierIsAlreadyPresentException ex){
		ResponseStructure<String> ressStructure = new ResponseStructure<String>();
		ressStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		ressStructure.setMessage("Carrier Is Already Present");
		ressStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(ressStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(CarrierNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> CarrierNotFoundException(CarrierNotFoundException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Carrier not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(TruckAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> TruckAlreadyPresentException(TruckAlreadyPresentException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Truck Already Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(TruckNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> TruckNotFoundException(TruckNotFoundException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Truck Not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(DriverAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> DriverAlreadyPresentException(DriverAlreadyPresentException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Driver Already Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(DriverNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> DriverNotFoundException(DriverNotFoundException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Driver not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(LoadingUnloadingAddressAreSameException.class)
	public ResponseEntity<ResponseStructure<String>> LoadingUnloadingAddressAreSameException(LoadingUnloadingAddressAreSameException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Loading and unloading addresses are same");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(LoadingAddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> LoadingAddressNotFoundException(LoadingAddressNotFoundException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Loading address not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(UnloadingAddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> UnloadingAddressNotFoundException(UnloadingAddressNotFoundException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("UnLoading address not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(CargoWeightOverloadedException.class)
	public ResponseEntity<ResponseStructure<String>> CargoWeightOverloadedException(CargoWeightOverloadedException ex){
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.REQUESTED_RANGE_NOT_SATISFIABLE.value());
		resStructure.setMessage("Cargo Weight Overloaded Exception");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.REQUESTED_RANGE_NOT_SATISFIABLE);
	}
}
