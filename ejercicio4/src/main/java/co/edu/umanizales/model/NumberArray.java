package co.edu.umanizales.model;

public class NumberArray {
    private int[] numbers;

    public NumberArray(int size) {
        this.numbers = new int[size];
    }

    public void setNumber(int index, int value) {
        this.numbers[index] = value;
    }

    public int[] getNumbers() {
        return numbers;
    }

    public int getSize() {
        return numbers.length;
    }
}
