package co.edu.umanizales.model;

public class NumberFactorial {
    private int[] numbers;
    private long[] factorials;
    private int size;

    public NumberFactorial(int size) {
        this.size = size;
        this.numbers = new int[size];
        this.factorials = new long[size];
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumber(int index, int number) {
        this.numbers[index] = number;
    }

    public long[] getFactorials() {
        return factorials;
    }

    public void setFactorial(int index, long factorial) {
        this.factorials[index] = factorial;
    }

    public int getSize() {
        return size;
    }
}
