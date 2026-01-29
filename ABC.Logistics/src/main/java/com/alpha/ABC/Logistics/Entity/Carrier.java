package com.alpha.ABC.Logistics.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.TableGenerator;

@Entity
public class Carrier {
	@Id
	@TableGenerator(name = "carrier_id", initialValue = 200, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "carrier_id")
	private int id;
	private String name;
	private String mail;
	private long contact;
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
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public Carrier(int id, String name, String mail, long contact) {
		super();
		this.id = id;
		this.name = name;
		this.mail = mail;
		this.contact = contact;
	}
	public Carrier() {
		super();
	}
	
}
