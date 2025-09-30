package co.edu.umanizales.controller;

import co.edu.umanizales.model.NumberArray;
import co.edu.umanizales.service.NumberService;
import java.util.Scanner;

public class NumberController {
    private NumberService numberService;
    private Scanner scanner;

    public NumberController() {
        this.numberService = new NumberService();
        this.scanner = new Scanner(System.in);
    }

    public void readNumbers(NumberArray numberArray) {
        System.out.println("Ingrese 10 números enteros:");
        
        for (int i = 0; i < numberArray.getSize(); i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int number = scanner.nextInt();
            numberArray.setNumber(i, number);
        }
    }

    public void processAndDisplay(NumberArray numberArray) {
        System.out.println("\n--- Números ingresados ---");
        int[] numbers = numberArray.getNumbers();
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Posición " + i + ": " + numbers[i]);
        }
        
        String positions = numberService.findPositionsEndingWithFour(numberArray);
        
        if (!positions.isEmpty()) {
            System.out.println("\nLos números que terminan en 4 están en las posiciones: " + positions);
        } else {
            System.out.println("\nNo se encontraron números que terminen en 4.");
        }
    }
    
    public void closeScanner() {
        scanner.close();
    }
}
