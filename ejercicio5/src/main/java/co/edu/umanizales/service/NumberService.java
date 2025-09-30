package co.edu.umanizales.service;

import co.edu.umanizales.model.NumberArray;
import java.util.HashMap;
import java.util.Map;

public class NumberService {
    
    public void findMaxAndCount(NumberArray numberArray) {
        int[] numbers = numberArray.getNumbers();
        if (numbers.length == 0) return;
        
        // Encontrar el número mayor
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        
        // Contar cuántas veces aparece el número mayor
        int count = 0;
        for (int number : numbers) {
            if (number == max) {
                count++;
            }
        }
        
        numberArray.setMaxNumber(max);
        numberArray.setMaxCount(count);
    }
}
