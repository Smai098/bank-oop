package org.example.pojoa.Ej4.model;

import java.util.Objects;

public class Client {
    private String nif;
    private String name;
    private String surName;

    public Client(String nif, String name, String surName) {
        this.nif = nif;
        this.surName = surName;
        this.name = name;
    }
    public void showInfo(){
        System.out.println("Los datos del cliente son: " + name + ", " + surName + " y " + nif);
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(nif, client.nif) && Objects.equals(name, client.name) && Objects.equals(surName, client.surName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nif, name, surName);
    }

    @Override
    public String toString() {
        return "Client{" +
                "nif='" + nif + '\'' +
                ", name='" + name + '\'' +
                ", surName='" + surName + '\'' +
                '}';
    }
}

