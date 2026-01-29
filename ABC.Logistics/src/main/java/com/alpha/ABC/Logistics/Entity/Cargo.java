package com.alpha.ABC.Logistics.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cargo {
	@Id
	private int id;
	private String name;
	private String description;
	private double weigth;
	private int count;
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getWeigth() {
		return weigth;
	}
	public void setWeigth(double weigth) {
		this.weigth = weigth;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public Cargo(int id, String name, String description, double weigth, int count) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.weigth = weigth;
		this.count = count;
	}
	public Cargo() {
		super();
	}
	
}
