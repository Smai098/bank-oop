package org.example.pojoa.Ej4.readers;

import org.example.pojoa.Ej4.model.Client;

import java.util.Scanner;

public class ClientReader {
    private final Scanner scanner;

    public ClientReader(Scanner scanner){
        this.scanner = scanner;
    }

    public Client read(){
        System.out.println("Introduzca los datos del cliente");

        System.out.println("NIF");
        String nif = scanner.nextLine();

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Apellido");
        String surName = scanner.nextLine();

        return new Client(nif, name, surName);
    }
}
