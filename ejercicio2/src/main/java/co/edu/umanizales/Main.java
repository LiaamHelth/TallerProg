package co.edu.umanizales;

import co.edu.umanizales.controller.NumberController;
import co.edu.umanizales.model.NumberData;

public class Main {
    public static void main(String[] args) {
        NumberData numberData = new NumberData(10);
        NumberController controller = new NumberController();
        
        try {
            controller.readNumbers(numberData);
            controller.processAndDisplay(numberData);
        } finally {
            controller.closeScanner();
        }
    }
}
