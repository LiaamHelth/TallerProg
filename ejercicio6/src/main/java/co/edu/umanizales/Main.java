package co.edu.umanizales;

import co.edu.umanizales.controller.NumberController;
import co.edu.umanizales.model.NumberArray;

public class Main {
    public static void main(String[] args) {
        NumberArray numberArray = new NumberArray(10);
        NumberController controller = new NumberController();
        
        try {
            controller.readNumbers(numberArray);
            controller.processAndDisplay(numberArray);
        } finally {
            controller.closeScanner();
        }
    }
}
