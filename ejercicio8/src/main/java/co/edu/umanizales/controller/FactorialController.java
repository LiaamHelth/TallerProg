package co.edu.umanizales.controller;

import co.edu.umanizales.model.NumberFactorial;
import co.edu.umanizales.service.FactorialService;

import java.util.Scanner;

public class FactorialController {
    private final Scanner scanner;
    private final FactorialService factorialService;
    
    public FactorialController() {
        this.scanner = new Scanner(System.in);
        this.factorialService = new FactorialService();
    }
    
    public void processNumbers() {
        final int SIZE = 10;
        NumberFactorial numberFactorial = new NumberFactorial(SIZE);
        
        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numberFactorial.setNumber(i, scanner.nextInt());
        }
        
        // Calcular factoriales
        factorialService.calculateFactorials(numberFactorial);
        
        // Mostrar resultados
        displayResults(numberFactorial);
    }
    
    private void displayResults(NumberFactorial numberFactorial) {
        System.out.println("\n--- Resultados ---");
        System.out.println("Número\tFactorial");
        System.out.println("-----------------");
        
        for (int i = 0; i < numberFactorial.getSize(); i++) {
            int number = numberFactorial.getNumbers()[i];
            long factorial = numberFactorial.getFactorials()[i];
            
            System.out.print(number + "\t");
            
            if (factorial == -1) {
                System.out.println("No existe factorial de números negativos");
            } else if (factorial == -2) {
                System.out.println("El factorial es demasiado grande para ser representado");
            } else {
                System.out.println(factorial);
            }
        }
    }
    
    public void closeScanner() {
        scanner.close();
    }
}
