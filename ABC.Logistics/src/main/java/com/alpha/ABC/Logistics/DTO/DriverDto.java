package com.alpha.ABC.Logistics.DTO;

public class DriverDto {
	private int id;
	private String name;
	private long contact;
	private int carrier;
	private int truck;
	public int getCarrier() {
		return carrier;
	}
	public void setCarrier(int carrier) {
		this.carrier = carrier;
	}
	public int getTruck() {
		return truck;
	}
	public void setTruck(int truck) {
		this.truck = truck;
	}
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
	
	public DriverDto(int id, String name, long contact, int carrier, int truck) {
		super();
		this.id = id;
		this.name = name;
		this.contact = contact;
		this.carrier = carrier;
		this.truck = truck;
	}
	public DriverDto() {
		super();
	}
	
}
