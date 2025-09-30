package co.edu.umanizales.model;

public class NumberData {
    private int[] numbers;
    private int maxPrime;
    private int maxPrimePosition;

    public NumberData(int size) {
        this.numbers = new int[size];
        this.maxPrime = -1;
        this.maxPrimePosition = -1;
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumber(int index, int value) {
        this.numbers[index] = value;
    }

    public int getMaxPrime() {
        return maxPrime;
    }

    public void setMaxPrime(int maxPrime) {
        this.maxPrime = maxPrime;
    }

    public int getMaxPrimePosition() {
        return maxPrimePosition;
    }

    public void setMaxPrimePosition(int maxPrimePosition) {
        this.maxPrimePosition = maxPrimePosition;
    }
}
