package com.edu.uptc.handlingparking.persistence;

import com.edu.uptc.handlingparking.constants.CommonConstants;
import com.edu.uptc.handlingparking.enums.ETypeFile;
import com.edu.uptc.handlingparking.interfaces.IActionsFile;
import com.edu.uptc.handlingparking.model.VehicleRate;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class HandlingPersistenceVehicleRate extends FilePlain implements IActionsFile {

    private List<VehicleRate> rates;

    public HandlingPersistenceVehicleRate() {
        this.rates = new ArrayList<>();
    }

    private void loadFileCSV() {
        List<String> lines = this.reader(config.getPathFiles().concat(config.getNameFileCSV()));
        for (String row : lines) {
            StringTokenizer tokens = new StringTokenizer(row, CommonConstants.SEMICOLON);
            while (tokens.hasMoreElements()) {
                String type = tokens.nextToken();
                double price = Double.parseDouble(tokens.nextToken());
                this.rates.add(new VehicleRate(type, price));
            }
        }
    }

    private void dumpFileCSV() {
        String ruta = config.getPathFiles().concat(config.getNameFileCSV());
        List<String> records = new ArrayList<>();
        for (VehicleRate rate : rates) {
            records.add(rate.getTypeVehicle().name() + CommonConstants.SEMICOLON + rate.getPrice());
        }
        this.writer(ruta, records);
    }

    @Override
    public void loadFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.CSV)) {
            loadFileCSV();
        }
    }

    @Override
    public void dumpFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.CSV)) {
            dumpFileCSV();
        }
    }

    public List<VehicleRate> getRates() { return rates; }
    public void setRates(List<VehicleRate> rates) { this.rates = rates; }
}
