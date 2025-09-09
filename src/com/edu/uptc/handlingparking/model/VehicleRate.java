package com.edu.uptc.handlingparking.model;

import com.edu.uptc.handlingparking.enums.TypeVehicle;

public class VehicleRate {
	
	private TypeVehicle typeVehicle;
	private double price;
	
	 public VehicleRate(String type, double price) {
	        this.typeVehicle = TypeVehicle.valueOf(type.toUpperCase());
	        this.price = price;
	    }
	 
	public VehicleRate(TypeVehicle typeVehicle, double price) {
		this.typeVehicle = typeVehicle;
		this.price = price;
	}
	
	public TypeVehicle getTypeVehicle() {
		return typeVehicle;
	}
	public void setTypeVehicle(TypeVehicle typeVehicle) {
		this.typeVehicle = typeVehicle;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "VehicleRate [typeVehicle=" + typeVehicle + ", price=" + price + "]";
	}
	
	
	
	
	
	
}
