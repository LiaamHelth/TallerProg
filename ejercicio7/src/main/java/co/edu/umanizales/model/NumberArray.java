package co.edu.umanizales.model;

public class NumberArray {
    private int[] numbers;
    private int maxSumPosition;
    private int maxSum;

    public NumberArray(int size) {
        this.numbers = new int[size];
        this.maxSumPosition = -1;
        this.maxSum = -1;
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumber(int index, int value) {
        this.numbers[index] = value;
    }

    public int getMaxSumPosition() {
        return maxSumPosition;
    }

    public void setMaxSumPosition(int maxSumPosition) {
        this.maxSumPosition = maxSumPosition;
    }

    public int getMaxSum() {
        return maxSum;
    }

    public void setMaxSum(int maxSum) {
        this.maxSum = maxSum;
    }

    public int getSize() {
        return numbers.length;
    }
}
