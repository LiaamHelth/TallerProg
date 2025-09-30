package co.edu.umanizales.service;

import co.edu.umanizales.model.NumberArray;

public class NumberService {
    
    public void calculateAverage(NumberArray numberArray) {
        int[] numbers = numberArray.getNumbers();
        int sum = 0;
        
        // Calcular la suma de los números
        for (int number : numbers) {
            sum += number;
        }
        
        // Calcular el promedio entero
        int average = sum / numbers.length;
        numberArray.setAverage(average);
        
        // Verificar si el promedio está en el arreglo
        for (int number : numbers) {
            if (number == average) {
                numberArray.setAverageExists(true);
                return;
            }
        }
        
        numberArray.setAverageExists(false);
    }
}
