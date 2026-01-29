package com.alpha.ABC.Logistics.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.TableGenerator;

@Entity
public class Truck {
	@Id
	@TableGenerator(name = "carrier_id", initialValue = 300, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "carrier_id")
	private int id;
	private String name;
	private int number;
	private double capacity;
	private String status;
	@ManyToOne
	@JoinColumn(name = "carrier_id")
	private Carrier carrier;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public double getCapacity() {
		return capacity;
	}
	public void setCapacity(double d) {
		this.capacity = d;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Carrier getCarrier() {
		return carrier;
	}
	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}
	
	public Truck(int id, String name, int number, double capacity, String status, Carrier carrier) {
		super();
		this.id = id;
		this.name = name;
		this.number = number;
		this.capacity = capacity;
		this.status = status;
		this.carrier = carrier;
	}
	public Truck() {
		super();
	}
	
}
