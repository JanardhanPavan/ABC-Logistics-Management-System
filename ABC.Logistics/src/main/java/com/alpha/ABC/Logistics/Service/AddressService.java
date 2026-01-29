package com.alpha.ABC.Logistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.Entity.Address;
import com.alpha.ABC.Logistics.Exception.AddressIsAlreadyPresentException;
import com.alpha.ABC.Logistics.Exception.AddressNotFoundException;
import com.alpha.ABC.Logistics.Repository.AddressRepository;

@Service
public class AddressService {
	@Autowired
	private AddressRepository addressRepository;

	public ResponseEntity<ResponseStructure<Address>> saveAddress(Address address) {
		Optional<Address> addressoptional = addressRepository.findById(address.getId());
		if(addressoptional.isPresent()) {
			throw new AddressIsAlreadyPresentException();
		}
		    Address addresss = addressRepository.save(address);
			ResponseStructure<Address> responseStructure = new ResponseStructure<Address>();
			responseStructure.setStatuscode(HttpStatus.CREATED.value());
			responseStructure.setMessage("Address Stored");
			responseStructure.setData(addresss);
			return new ResponseEntity<ResponseStructure<Address>>(responseStructure, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Address>> findAddressById(int id) {
		Optional<Address> addressoptional = addressRepository.findById(id);
		if(!addressoptional.isPresent()) {
			throw new AddressNotFoundException();
		}
			ResponseStructure<Address> responseStructure = new ResponseStructure<Address>();
			responseStructure.setStatuscode(HttpStatus.FOUND.value());
			responseStructure.setMessage("Address with id: " + id +" is Found");
			responseStructure.setData(addressoptional.get());
			return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.FOUND);
		
	}

	public ResponseEntity<ResponseStructure<Address>> deleteAddressById(int id) {
		Optional<Address> optionalAddress = addressRepository.findById(id);
		if(!optionalAddress.isPresent()) {
			throw new AddressNotFoundException();
		}
		addressRepository.deleteById(id);
		
		ResponseStructure<Address> resStructure = new ResponseStructure<Address>();
		resStructure.setStatuscode(HttpStatus.OK.value());
		resStructure.setMessage("Address With Id : "+id+ " is Deleted");
		resStructure.setData(optionalAddress.get());
		
		return new ResponseEntity<ResponseStructure<Address>>(resStructure, HttpStatus.OK);
	}
	
	

	

}
