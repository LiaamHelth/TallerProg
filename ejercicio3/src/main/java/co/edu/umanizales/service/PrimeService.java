package co.edu.umanizales.service;

import co.edu.umanizales.model.PrimeNumbers;

public class PrimeService {
    
    public void findPrimesInRange(PrimeNumbers primeNumbers, int min, int max) {
        int number = min;
        while (number <= max && primeNumbers.getCount() < primeNumbers.getPrimes().length) {
            if (isPrime(number)) {
                primeNumbers.addPrime(number);
            }
            number++;
        }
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
