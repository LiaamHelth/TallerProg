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
        
        for (int i = 0; i < numberArray.getNumbers().length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int number = scanner.nextInt();
            numberArray.setNumber(i, number);
        }
    }

    public void processAndDisplay(NumberArray numberArray) {
        numberService.calculateAverage(numberArray);
        
        System.out.println("\n--- Números ingresados ---");
        int[] numbers = numberArray.getNumbers();
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Posición " + i + ": " + numbers[i]);
        }
        
        System.out.println("\nEl promedio entero es: " + numberArray.getAverage());
        
        if (numberArray.isAverageExists()) {
            System.out.println("El promedio SÍ está en el arreglo.");
        } else {
            System.out.println("El promedio NO está en el arreglo.");
        }
    }
    
    public void closeScanner() {
        scanner.close();
    }
}
