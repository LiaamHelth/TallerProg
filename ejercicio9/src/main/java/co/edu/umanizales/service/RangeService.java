package co.edu.umanizales.service;

import co.edu.umanizales.model.NumberRange;

public class RangeService {
    
    public String generateRanges(NumberRange numberRange) {
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < numberRange.getSize(); i++) {
            int currentNumber = numberRange.getNumbers()[i];
            result.append("\nNúmero: ").append(currentNumber).append("\nRango: ");
            
            if (currentNumber > 1) {
                for (int j = 1; j <= currentNumber; j++) {
                    result.append(j);
                    if (j < currentNumber) {
                        result.append(", ");
                    }
                }
            } else if (currentNumber < 1) {
                for (int j = 1; j >= currentNumber; j--) {
                    result.append(j);
                    if (j > currentNumber) {
                        result.append(", ");
                    }
                }
            } else {
                result.append("1");
            }
            result.append("\n");
        }
        
        return result.toString();
    }
}
