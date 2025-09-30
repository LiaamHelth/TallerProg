package co.edu.umanizales.controller;

import co.edu.umanizales.model.ArrayData;
import co.edu.umanizales.service.ArrayService;
import java.util.Scanner;

public class ArrayController {
    private ArrayService arrayService;

    public ArrayController() {
        this.arrayService = new ArrayService();
    }

    public void readNumbers(ArrayData arrayData, Scanner scanner) {
        int[] numbers = arrayData.getNumbers();
        System.out.println("Ingrese 10 números enteros:");
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
    }

    public void processAndDisplay(ArrayData arrayData) {
        arrayService.findMaxPosition(arrayData);
        
        System.out.println("\n--- Resultados ---");
        System.out.println("Números ingresados:");
        int[] numbers = arrayData.getNumbers();
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Posición " + i + ": " + numbers[i]);
        }
        
        System.out.println("\nEl mayor número es: " + arrayData.getMaxValue());
        System.out.println("Se encuentra en la posición: " + arrayData.getMaxPosition());
    }
}
