package co.edu.umanizales.model;

public class ArrayData {
    private int[] numbers;
    private int maxValue;
    private int maxPosition;

    public ArrayData(int size) {
        this.numbers = new int[size];
        this.maxValue = Integer.MIN_VALUE;
        this.maxPosition = -1;
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumbers(int[] numbers) {
        this.numbers = numbers;
    }

    public int getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(int maxValue) {
        this.maxValue = maxValue;
    }

    public int getMaxPosition() {
        return maxPosition;
    }

    public void setMaxPosition(int maxPosition) {
        this.maxPosition = maxPosition;
    }
}
