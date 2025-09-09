package com.edu.uptc.handlingparking.persistence;

import com.edu.uptc.handlingparking.constants.CommonConstants;
import com.edu.uptc.handlingparking.enums.ETypeFile;
import com.edu.uptc.handlingparking.enums.TypeVehicle;
import com.edu.uptc.handlingparking.interfaces.IActionsFile;
import com.edu.uptc.handlingparking.model.Vehicle;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class HandlingPersistenceVehicle extends FilePlain implements IActionsFile {

    private List<Vehicle> vehicles;

    public HandlingPersistenceVehicle() {
        this.vehicles = new ArrayList<>();
    }

    private void loadFileXML() {
        try {
            File file = new File(config.getPathFiles().concat(config.getNameFileXML()));
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(file);
            NodeList list = document.getElementsByTagName(CommonConstants.NAME_TAG_VEHICLE);

            for (int i = 0; i < list.getLength(); i++) {
                String plate = document.getElementsByTagName("licensePlate").item(i).getTextContent();
                String type = document.getElementsByTagName("typeVehicle").item(i).getTextContent();
                String owner = document.getElementsByTagName("owner").item(i).getTextContent();
                String model = document.getElementsByTagName("model").item(i).getTextContent();
                String color = document.getElementsByTagName("color").item(i).getTextContent();
                double price = Double.parseDouble(document.getElementsByTagName("pricePerHour").item(i).getTextContent());

                TypeVehicle typeVehicle = TypeVehicle.valueOf(type.toUpperCase());

                vehicles.add(new Vehicle(plate, typeVehicle, owner, model, color, price));
            }
        } catch (Exception e) {
            System.out.println("Error cargando vehículos XML: " + e.getMessage());
        }
    }

    private void dumpFileXML() {
        String ruta = config.getPathFiles().concat(config.getNameFileXML());
        List<String> records = new ArrayList<>();
        records.add("<XML version=\"1.0\" encoding=\"UTF-8\">");
        for (Vehicle v : vehicles) {
            records.add("<vehicle>");
            records.add("\t<licensePlate>" + v.getLicensePlate() + "</licensePlate>");
            records.add("\t<typeVehicle>" + v.getTypeVehicle() + "</typeVehicle>");
            records.add("\t<owner>" + v.getOwner() + "</owner>");
            records.add("\t<model>" + v.getModel() + "</model>");
            records.add("\t<color>" + v.getColor() + "</color>");
            records.add("\t<pricePerHour>" + v.getPricePerHour() + "</pricePerHour>");
            records.add("</vehicle>");
        }
        records.add("</XML>");
        this.writer(ruta, records);
    }

    @Override
    public void loadFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.XML)) {
            loadFileXML();
        }
    }

    @Override
    public void dumpFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.XML)) {
            dumpFileXML();
        }
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}
