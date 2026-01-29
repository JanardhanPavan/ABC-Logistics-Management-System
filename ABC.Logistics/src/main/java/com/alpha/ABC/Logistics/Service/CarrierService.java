package com.alpha.ABC.Logistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.Entity.Carrier;
import com.alpha.ABC.Logistics.Exception.CarrierIsAlreadyPresentException;
import com.alpha.ABC.Logistics.Exception.CarrierNotFoundException;
import com.alpha.ABC.Logistics.Repository.CarrierRepository;

@Service
public class CarrierService {
	@Autowired
	private CarrierRepository carrierRepository;

	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier(Carrier carrier) {
		Optional<Carrier> cOptional = carrierRepository.findById(carrier.getId());
		if(cOptional.isPresent()) {
			throw new CarrierIsAlreadyPresentException();
		}else {
			Carrier carrier2 =  carrierRepository.save(carrier);
			ResponseStructure<Carrier> responseStructure = new ResponseStructure<Carrier>();
			responseStructure.setStatuscode(HttpStatus.CREATED.value());
			responseStructure.setMessage("Carrier Saved Sucessfully");
			responseStructure.setData(carrier2);
			return new ResponseEntity<ResponseStructure<Carrier>>(responseStructure,HttpStatus.CREATED);
		
		}
	}

	public ResponseEntity<ResponseStructure<Carrier>> findCarrierById(int id) {
		Optional<Carrier> optionalcarrier = carrierRepository.findById(id);
		
		if(!optionalcarrier.isPresent()) {
			throw new CarrierNotFoundException();
		}
			ResponseStructure<Carrier> responseStructure = new ResponseStructure<Carrier>();
			responseStructure.setStatuscode(HttpStatus.FOUND.value());
			responseStructure.setMessage("Address with id "+id+" is found");
			responseStructure.setData(optionalcarrier.get());
			return new ResponseEntity<ResponseStructure<Carrier>>(responseStructure,HttpStatus.FOUND);
		
	}

	public ResponseEntity<ResponseStructure<Carrier>> deleteCarrierById(int id) {
		Optional<Carrier> optionalcarrier = carrierRepository.findById(id);
		if(!optionalcarrier.isPresent()) {
			throw new CarrierNotFoundException();
		}
		carrierRepository.deleteById(id);
		ResponseStructure<Carrier> resStructure = new ResponseStructure<Carrier>();
		resStructure.setStatuscode(HttpStatus.OK.value());
		resStructure.setMessage("Carrier with id "+id+" is deleted");
		resStructure.setData(optionalcarrier.get());
		return new ResponseEntity<ResponseStructure<Carrier>>(resStructure,HttpStatus.OK);
	}

}
