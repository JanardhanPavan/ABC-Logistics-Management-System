package com.alpha.ABC.Logistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logistics.DTO.ResponseStructure;
import com.alpha.ABC.Logistics.DTO.TruckDto;
import com.alpha.ABC.Logistics.Entity.Carrier;
import com.alpha.ABC.Logistics.Entity.Truck;
import com.alpha.ABC.Logistics.Exception.TruckAlreadyPresentException;

import com.alpha.ABC.Logistics.Exception.TruckNotFoundException;
import com.alpha.ABC.Logistics.Repository.CarrierRepository;
import com.alpha.ABC.Logistics.Repository.TruckRepository;

@Service
public class TruckService {
	@Autowired
	private TruckRepository truckrepository;
	@Autowired
	private CarrierRepository carrierRepository;

	public ResponseEntity<ResponseStructure<Truck>> saveTruck(TruckDto truckdto) {
		Optional<Truck>truckOptional = truckrepository.findById(truckdto.getId());
		if (truckOptional.isPresent()) {
			throw new TruckAlreadyPresentException();
		}
		Truck truck = new Truck();
		truck.setId(truckdto.getId());
		truck.setName(truckdto.getName());
		truck.setNumber(truckdto.getNumber());
		truck.setCapacity(truckdto.getCapacity());
		truck.setStatus(truckdto.getStatus());
		Carrier carrier = carrierRepository.findById(truckdto.getCarrier()) .orElseThrow(() -> new RuntimeException("Carrier not found with ID: " + truckdto.getCarrier()));
		truck.setCarrier(carrier);
		
		truckrepository.save(truck);
		ResponseStructure<Truck> responseStructure = new ResponseStructure<Truck>();
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Truck Saved Successfully");
		responseStructure.setData(truck);
		return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Truck>> findTruckById(int id) {
		Optional<Truck> truckOptional = truckrepository.findById(id);
		if (!truckOptional.isPresent()) {
			throw new TruckNotFoundException();
		}
		ResponseStructure<Truck> responseStructure = new  ResponseStructure<Truck>();
		responseStructure.setStatuscode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Truck with id "+id+" is found");
		responseStructure.setData(truckOptional.get());
		return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Truck>> deleteTruckById(int id) {
		Optional<Truck> truckOptional = truckrepository.findById(id);
		if (!truckOptional.isPresent()) {
			throw new TruckNotFoundException();
		}
		truckrepository.deleteById(id);
		ResponseStructure<Truck> responseStructure = new ResponseStructure<Truck>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Truck With id "+id+" is deleted");
		responseStructure.setData(truckOptional.get());
		return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.OK);
	}
	 

}
