package co.edu.umanizales.model;

public class NumberRange {
    private int[] numbers;
    private int size;

    public NumberRange(int size) {
        this.size = size;
        this.numbers = new int[size];
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumber(int index, int number) {
        this.numbers[index] = number;
    }

    public int getSize() {
        return size;
    }
}
