package com.alpha.ABC.Logistics.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.TableGenerator;

@Entity
public class Driver {
	@Id
	@TableGenerator(name = "carrier_id", initialValue = 400, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "carrier_id")
	private int id;
	private String name;
	private long contact;
	@OneToOne
	@JoinColumn(name = "truck_id")
	private Truck truck;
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
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public Truck getTruck() {
		return truck;
	}
	public void setTruck(Truck truck) {
		this.truck = truck;
	}
	public Carrier getCarrier() {
		return carrier;
	}
	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}
	public Driver(int id, String name, long contact, Truck truck, Carrier carrier) {
		super();
		this.id = id;
		this.name = name;
		this.contact = contact;
		this.truck = truck;
		this.carrier = carrier;
	}
	public Driver() {
		super();
	}
	
	
}
