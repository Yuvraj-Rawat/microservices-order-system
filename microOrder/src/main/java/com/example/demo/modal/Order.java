package com.example.demo.modal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="orders")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int oid;
	@Column
	private int uid;
	@Column
	private int pid;
	@Column
	private int oQuantity;
	@Column
	private String oStatus;
	
	
	public int getOid() {
		return oid;
	}
	public void setOid(int oid) {
		this.oid = oid;
	}
	public int getUid() {
		return uid;
	}
	public void setUid(int uid) {
		this.uid = uid;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public int getOQuantity() {
		return oQuantity;
	}
	public void setOQuantity(int oQuantity) {
		this.oQuantity = oQuantity;
	}
	public String getOStatus() {
		return oStatus;
	}
	public void setOStatus(String oStatus) {
		this.oStatus = oStatus;
	}
		
}
