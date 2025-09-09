package com.edu.uptc.handlingparking.persistence;

import com.edu.uptc.handlingparking.enums.ETypeFile;
import com.edu.uptc.handlingparking.interfaces.IActionsFile;
import com.edu.uptc.handlingparking.model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HandlingPersistenceUser extends FilePlain implements IActionsFile {

    private List<User> users;

    public HandlingPersistenceUser() {
        this.users = new ArrayList<>();
    }

    @SuppressWarnings("unchecked")
    private void loadFileSerializate() {
        try (FileInputStream fileIn = new FileInputStream(config.getPathFiles().concat(config.getNameFileSer()));
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            this.users = (List<User>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            this.users = new ArrayList<>();
        }
    }

    private void dumpFileSerializate() {
        try (FileOutputStream fileOut = new FileOutputStream(config.getPathFiles().concat(config.getNameFileSer()));
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(this.users);
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    @Override
    public void loadFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.SER)) {
            loadFileSerializate();
        }
    }

    @Override
    public void dumpFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.SER)) {
            dumpFileSerializate();
        }
    }

    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }
}
