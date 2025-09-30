package co.edu.umanizales.controller;

import co.edu.umanizales.model.NumberArray;
import co.edu.umanizales.service.NumberService;

import java.util.Scanner;

public class NumberController {
    private final Scanner scanner;
    private final NumberService numberService;
    
    public NumberController() {
        this.scanner = new Scanner(System.in);
        this.numberService = new NumberService();
    }
    
    public void processNumbers() {
        NumberArray numberArray = new NumberArray(10);
        
        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numberArray.setNumber(i, scanner.nextInt());
        }
        
        numberService.findNumberWithMaxDigitSum(numberArray);
        
        displayResults(numberArray);
    }
    
    private void displayResults(NumberArray numberArray) {
        System.out.println("\n--- Números ingresados ---");
        for (int i = 0; i < numberArray.getSize(); i++) {
            System.out.println("Posición " + i + ": " + numberArray.getNumbers()[i]);
        }
        
        int maxSumPos = numberArray.getMaxSumPosition();
        if (maxSumPos != -1) {
            System.out.println("\nEl número con mayor suma de dígitos es: " + 
                             numberArray.getNumbers()[maxSumPos]);
            System.out.println("Posición en el arreglo: " + maxSumPos);
            System.out.println("Suma de sus dígitos: " + numberArray.getMaxSum());
        }
    }
    
    public void closeScanner() {
        scanner.close();
    }
}
