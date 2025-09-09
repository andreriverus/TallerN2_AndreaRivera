package com.edu.uptc.handlingparking.model;

import com.edu.uptc.handlingparking.enums.TypeVehicle;

public class Vehicle {
	private String licensePlate;
    private TypeVehicle typeVehicle;
    private String owner;
    private String model;
    private String color;
    private double pricePerHour;
    
    public Vehicle(String licensePlate, TypeVehicle typeVehicle, String owner, String model, String color, double pricePerHour) {
        this.licensePlate = licensePlate;
        this.typeVehicle = typeVehicle;
        this.owner = owner;
        this.model = model;
        this.color = color;
        this.pricePerHour = pricePerHour;
    }
    
	
	public String getLicensePlate() {
		return licensePlate;
	}
	public void setLicensePlate(String licensePlate) {
		this.licensePlate = licensePlate;
	}
	public TypeVehicle getTypeVehicle() {
		return typeVehicle;
	}
	public void setTypeVehicle(TypeVehicle typeVehicle) {
		this.typeVehicle = typeVehicle;
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double getPricePerHour() {
		return pricePerHour;
	}
	public void setPricePerHour(double pricePerHour) {
		this.pricePerHour = pricePerHour;
	}
	
	@Override
	public String toString() {
		return "Vehicle [licensePlate=" + licensePlate + ", typeVehicle=" + typeVehicle + ", owner=" + owner
				+ ", model=" + model + ", color=" + color + ", pricePerHour=" + pricePerHour + "]";
	}
    
    

}
