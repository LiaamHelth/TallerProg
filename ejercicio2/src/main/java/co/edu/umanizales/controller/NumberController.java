package co.edu.umanizales.controller;

import co.edu.umanizales.model.NumberData;
import co.edu.umanizales.service.NumberService;
import java.util.Scanner;

public class NumberController {
    private NumberService numberService;
    private Scanner scanner;

    public NumberController() {
        this.numberService = new NumberService();
        this.scanner = new Scanner(System.in);
    }

    public void readNumbers(NumberData numberData) {
        System.out.println("Ingrese 10 números enteros:");
        
        for (int i = 0; i < numberData.getNumbers().length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int number = scanner.nextInt();
            numberData.setNumber(i, number);
        }
    }

    public void processAndDisplay(NumberData numberData) {
        numberService.findMaxPrime(numberData);
        
        System.out.println("\n--- Resultados ---");
        System.out.println("Números ingresados:");
        int[] numbers = numberData.getNumbers();
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Posición " + i + ": " + numbers[i] + 
                             (numberService.isPrime(numbers[i]) ? " (primo)" : ""));
        }
        
        if (numberData.getMaxPrimePosition() != -1) {
            System.out.println("\nEl mayor número primo es: " + numberData.getMaxPrime());
            System.out.println("Se encuentra en la posición: " + numberData.getMaxPrimePosition());
        } else {
            System.out.println("\nNo se encontraron números primos en la lista.");
        }
    }
    
    public void closeScanner() {
        scanner.close();
    }
}
