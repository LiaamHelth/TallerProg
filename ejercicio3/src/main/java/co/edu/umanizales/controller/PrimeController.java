package co.edu.umanizales.controller;

import co.edu.umanizales.model.PrimeNumbers;
import co.edu.umanizales.service.PrimeService;

public class PrimeController {
    private PrimeService primeService;

    public PrimeController() {
        this.primeService = new PrimeService();
    }

    public void findAndDisplayPrimes() {
        PrimeNumbers primeNumbers = new PrimeNumbers(10);
        primeService.findPrimesInRange(primeNumbers, 100, 300);
        
        System.out.println("\n--- Números primos encontrados entre 100 y 300 ---");
        int[] primes = primeNumbers.getPrimes();
        for (int i = 0; i < primeNumbers.getCount(); i++) {
            System.out.println((i + 1) + ". " + primes[i]);
        }
        
        if (primeNumbers.getCount() < 10) {
            System.out.println("\n¡Solo se encontraron " + primeNumbers.getCount() + " números primos en el rango!");
        }
    }
}
