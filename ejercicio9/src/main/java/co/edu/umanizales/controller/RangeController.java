package co.edu.umanizales.controller;

import co.edu.umanizales.model.NumberRange;
import co.edu.umanizales.service.RangeService;

import java.util.Scanner;

public class RangeController {
    private final Scanner scanner;
    private final RangeService rangeService;
    
    public RangeController() {
        this.scanner = new Scanner(System.in);
        this.rangeService = new RangeService();
    }
    
    public void processNumbers() {
        final int SIZE = 10;
        NumberRange numberRange = new NumberRange(SIZE);
        
        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numberRange.setNumber(i, scanner.nextInt());
        }
        
        // Generar y mostrar los rangos
        displayResults(numberRange);
    }
    
    private void displayResults(NumberRange numberRange) {
        System.out.println("\n--- Rangos generados ---");
        String result = rangeService.generateRanges(numberRange);
        System.out.println(result);
    }
    
    public void closeScanner() {
        scanner.close();
    }
}
