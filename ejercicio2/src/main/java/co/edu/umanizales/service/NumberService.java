package co.edu.umanizales.service;

import co.edu.umanizales.model.NumberData;

public class NumberService {
    
    public void findMaxPrime(NumberData numberData) {
        int maxPrime = -1;
        int maxPrimePosition = -1;
        
        for (int i = 0; i < numberData.getNumbers().length; i++) {
            int currentNumber = numberData.getNumbers()[i];
            if (isPrime(currentNumber) && currentNumber > maxPrime) {
                maxPrime = currentNumber;
                maxPrimePosition = i;
            }
        }
        
        numberData.setMaxPrime(maxPrime);
        numberData.setMaxPrimePosition(maxPrimePosition);
    }
    
    public boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
