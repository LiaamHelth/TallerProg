package co.edu.umanizales.service;

import co.edu.umanizales.model.ArrayData;

public class ArrayService {
    
    public void findMaxPosition(ArrayData arrayData) {
        int[] numbers = arrayData.getNumbers();
        int maxValue = Integer.MIN_VALUE;
        int maxPosition = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxPosition = i;
            }
        }

        arrayData.setMaxValue(maxValue);
        arrayData.setMaxPosition(maxPosition);
    }
}
