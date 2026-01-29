package com.alpha.ABC.Logistics.DTO;

public class OrderDto {
	private int id;
	private String orderdate;
	private int corgoid;
	private String corgoname;
	private String description;
	private double corgoweight;
	private int corgocount;
	private int loadingAddressId;
	private int unloadingAddressId;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOrderdate() {
		return orderdate;
	}
	public void setOrderdate(String orderdate) {
		this.orderdate = orderdate;
	}
	public int getCorgoid() {
		return corgoid;
	}
	public void setCorgoid(int corgoid) {
		this.corgoid = corgoid;
	}
	public String getCorgoname() {
		return corgoname;
	}
	public void setCorgoname(String corgoname) {
		this.corgoname = corgoname;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getCorgoweight() {
		return corgoweight;
	}
	public void setCorgoweight(double corgoweight) {
		this.corgoweight = corgoweight;
	}
	public int getCorgocount() {
		return corgocount;
	}
	public void setCorgocount(int corgocount) {
		this.corgocount = corgocount;
	}
	public int getloadingAddressId() {
		return loadingAddressId;
	}
	public void setloadingAddressId(int loadingAddressId) {
		this.loadingAddressId = loadingAddressId;
	}
	public int getunloadingAddressId() {
		return unloadingAddressId;
	}
	public void setunloadingAddressId(int unloadingAddressId) {
		this.unloadingAddressId = unloadingAddressId;
	}
	public OrderDto(int id, String orderdate, int corgoid, String corgoname, String description, double corgoweight,
			int corgocount, int loadingAddressId, int unloadingAddressId) {
		super();
		this.id = id;
		this.orderdate = orderdate;
		this.corgoid = corgoid;
		this.corgoname = corgoname;
		this.description = description;
		this.corgoweight = corgoweight;
		this.corgocount = corgocount;
		this.loadingAddressId = loadingAddressId;
		this.unloadingAddressId = unloadingAddressId;
	}
	public OrderDto() {
		super();
	}
	
}
