package co.edu.umanizales;

import co.edu.umanizales.controller.RangeController;

public class Main {
    public static void main(String[] args) {
        RangeController controller = new RangeController();
        try {
            controller.processNumbers();
        } finally {
            controller.closeScanner();
        }
    }
}
