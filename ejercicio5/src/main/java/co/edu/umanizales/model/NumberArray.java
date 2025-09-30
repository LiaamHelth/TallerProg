package co.edu.umanizales.model;

public class NumberArray {
    private int[] numbers;
    private int maxNumber;
    private int maxCount;

    public NumberArray(int size) {
        this.numbers = new int[size];
        this.maxNumber = Integer.MIN_VALUE;
        this.maxCount = 0;
    }

    public void setNumber(int index, int value) {
        this.numbers[index] = value;
    }

    public int[] getNumbers() {
        return numbers;
    }

    public int getMaxNumber() {
        return maxNumber;
    }

    public void setMaxNumber(int maxNumber) {
        this.maxNumber = maxNumber;
    }

    public int getMaxCount() {
        return maxCount;
    }

    public void setMaxCount(int maxCount) {
        this.maxCount = maxCount;
    }
}
