package com.edu.uptc.handlingparking.persistence;

import com.edu.uptc.handlingparking.constants.CommonConstants;
import com.edu.uptc.handlingparking.enums.ETypeFile;
import com.edu.uptc.handlingparking.interfaces.IActionsFile;
import com.edu.uptc.handlingparking.model.RecordParking;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

public class HandlingPersistenceRecordParking extends FilePlain implements IActionsFile {

    private List<RecordParking> records;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public HandlingPersistenceRecordParking() {
        this.records = new ArrayList<>();
    }

    private void loadFileJSON() {
        List<String> lines = this.reader(config.getPathFiles().concat(config.getNameFileJson())).stream()
                .filter(line -> !line.equals("[") && !line.equals("]") &&
                        !line.equals(CommonConstants.BREAK_LINE) &&
                        !line.trim().isEmpty() && !line.trim().isBlank())
                .collect(Collectors.toList());

        for (String line : lines) {
            line = line.replace("{", "").replace("},", "").replace("}", "");
            StringTokenizer tokens = new StringTokenizer(line, ",");
            String plate = tokens.nextToken().split(":")[1].replace("\"", "");
            String entry = tokens.nextToken().split(":")[1].replace("\"", "");
            String departure = tokens.nextToken().split(":")[1].replace("\"", "");
            double total = Double.parseDouble(tokens.nextToken().split(":")[1]);

            records.add(new RecordParking(plate, entry, departure, total));
        }
    }

    private void dumpFileJSON() {
        String ruta = config.getPathFiles().concat(config.getNameFileJson());
        List<String> content = new ArrayList<>();
        content.add(CommonConstants.OPENING_BRACKET);

        int contador = 0;
        int total = records.size();
        for (RecordParking r : records) {
            StringBuilder json = new StringBuilder();
            json.append("{");
            json.append("\"licensePlate\":\"").append(r.getLicensePlate()).append("\",");

            json.append("\"entryTime\":\"")
                    .append(r.getEntryTime() != null ? r.getEntryTime().format(FORMATTER) : "null").append("\",");
            json.append("\"departureTime\":\"")
                    .append(r.getDepartureTime() != null ? r.getDepartureTime().format(FORMATTER) : "null").append("\",");

            json.append("\"total\":").append(r.getTotal());
            json.append("}");
            contador++;
            if (contador < total) json.append(",");
            content.add(json.toString());
        }
        content.add(CommonConstants.CLOSING_BRACKET);

        this.writer(ruta, content);
    }

    @Override
    public void loadFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.JSON)) {
            loadFileJSON();
        }
    }

    @Override
    public void dumpFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.JSON)) {
            dumpFileJSON();
        }
    }

    public List<RecordParking> getRecords() { return records; }
    public void setRecords(List<RecordParking> records) { this.records = records; }
}
