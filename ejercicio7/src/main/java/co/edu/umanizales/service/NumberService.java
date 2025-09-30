package co.edu.umanizales.service;

import co.edu.umanizales.model.NumberArray;

public class NumberService {
    
    public void findNumberWithMaxDigitSum(NumberArray numberArray) {
        int maxSum = -1;
        int maxSumPosition = -1;
        
        for (int i = 0; i < numberArray.getSize(); i++) {
            int currentNumber = numberArray.getNumbers()[i];
            int currentSum = calculateDigitSum(Math.abs(currentNumber));
            
            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxSumPosition = i;
            }
        }
        
        numberArray.setMaxSum(maxSum);
        numberArray.setMaxSumPosition(maxSumPosition);
    }
    
    private int calculateDigitSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }
}
