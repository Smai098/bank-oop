package org.example.pojoa.Ej4.readers;

import org.example.pojoa.Ej4.model.Account;
import org.example.pojoa.Ej4.model.Bank;

import java.util.Scanner;

public class BankReader {
    private final Scanner scanner;
    private final AccountReader accountReader;

    public BankReader(Scanner scanner, AccountReader accountReader) {
        this.scanner = scanner;
        this.accountReader = accountReader;
    }
    public Bank read(){
        System.out.println("INtroduce los datos del banco");

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Cantas cuentas tiene?");
        int cantAccount = scanner.nextInt();
        scanner.nextLine();
        Account[] accounts = new Account[cantAccount];
        for (int i = 0; i < accounts.length; i++){
            accounts[i] = accountReader.read();
        }
        return new Bank(name, accounts);
    }
}
