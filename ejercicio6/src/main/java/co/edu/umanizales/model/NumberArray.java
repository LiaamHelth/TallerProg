package co.edu.umanizales.model;

public class NumberArray {
    private int[] numbers;
    private int average;
    private boolean averageExists;

    public NumberArray(int size) {
        this.numbers = new int[size];
        this.average = 0;
        this.averageExists = false;
    }

    public void setNumber(int index, int value) {
        this.numbers[index] = value;
    }

    public int[] getNumbers() {
        return numbers;
    }

    public int getAverage() {
        return average;
    }

    public void setAverage(int average) {
        this.average = average;
    }

    public boolean isAverageExists() {
        return averageExists;
    }

    public void setAverageExists(boolean averageExists) {
        this.averageExists = averageExists;
    }
}
