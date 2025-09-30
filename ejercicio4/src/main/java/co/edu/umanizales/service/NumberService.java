package co.edu.umanizales.service;

import co.edu.umanizales.model.NumberArray;

public class NumberService {
    
    public boolean endsWithFour(int number) {
        // Usamos valor absoluto para manejar números negativos
        return Math.abs(number) % 10 == 4;
    }
    
    public String findPositionsEndingWithFour(NumberArray numberArray) {
        StringBuilder positions = new StringBuilder();
        int[] numbers = numberArray.getNumbers();
        
        for (int i = 0; i < numbers.length; i++) {
            if (endsWithFour(numbers[i])) {
                if (!positions.isEmpty()) {
                    positions.append(", ");
                }
                positions.append(i);
            }
        }
        
        return positions.toString();
    }
}
