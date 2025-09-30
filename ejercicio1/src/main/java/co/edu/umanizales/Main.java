package co.edu.umanizales;

import co.edu.umanizales.controller.ArrayController;
import co.edu.umanizales.model.ArrayData;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayData arrayData = new ArrayData(10);
        ArrayController controller = new ArrayController();
        
        controller.readNumbers(arrayData, scanner);
        controller.processAndDisplay(arrayData);
        
        scanner.close();
    }
}
