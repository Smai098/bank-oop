package org.example.pojoa.Ej4.readers;

import org.example.pojoa.Ej4.model.Account;
import org.example.pojoa.Ej4.model.Client;

import java.util.Scanner;

public class AccountReader {
    private final Scanner scanner;
    private final ClientReader clientReader;

    public AccountReader(Scanner scanner, ClientReader clientReader) {
        this.scanner = scanner;
        this.clientReader = clientReader;
    }
    public Account read(){
        System.out.println("Introduzca los datos de la cuenta");

        System.out.println("IBAN");
        String iban = scanner.nextLine();

        System.out.println("Saldo");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("CLiente");
        Client client = clientReader.read();

        return new Account(iban, balance, client);
    }
}
