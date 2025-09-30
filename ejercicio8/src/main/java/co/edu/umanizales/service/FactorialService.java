package co.edu.umanizales.service;

import co.edu.umanizales.model.NumberFactorial;

public class FactorialService {
    
    public void calculateFactorials(NumberFactorial numberFactorial) {
        for (int i = 0; i < numberFactorial.getSize(); i++) {
            int number = numberFactorial.getNumbers()[i];
            long factorial = calculateFactorial(number);
            numberFactorial.setFactorial(i, factorial);
        }
    }
    
    private long calculateFactorial(int number) {
        if (number < 0) {
            return -1; // Indica que no se puede calcular el factorial de un número negativo
        }
        if (number == 0 || number == 1) {
            return 1;
        }
        
        long result = 1;
        for (int i = 2; i <= number; i++) {
            result *= i;
            // Prevenir desbordamiento de enteros
            if (result < 0) {
                return -2; // Indica desbordamiento
            }
        }
        return result;
    }
}
