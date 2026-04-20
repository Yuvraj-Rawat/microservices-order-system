package com.example.demo.dto;

public class Orderdto {

	private int oid;
	private int oQuantity;
	private String oStatus;
	private Userdto userdto;
	private Productdto productdto;
	
	
	
	public Userdto getUserdto() {
		return userdto;
	}
	public void setUserdto(Userdto userdto) {
		this.userdto = userdto;
	}
	public Productdto getProductdto() {
		return productdto;
	}
	public void setProductdto(Productdto productdto) {
		this.productdto = productdto;
	}
	public int getOid() {
		return oid;
	}
	public void setOid(int oid) {
		this.oid = oid;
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
