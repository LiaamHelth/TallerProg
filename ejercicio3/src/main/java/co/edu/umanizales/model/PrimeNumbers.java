package co.edu.umanizales.model;

public class PrimeNumbers {
    private int[] primes;
    private int count;

    public PrimeNumbers(int size) {
        this.primes = new int[size];
        this.count = 0;
    }

    public void addPrime(int number) {
        if (count < primes.length) {
            primes[count] = number;
            count++;
        }
    }

    public int[] getPrimes() {
        return primes;
    }

    public int getCount() {
        return count;
    }
}
