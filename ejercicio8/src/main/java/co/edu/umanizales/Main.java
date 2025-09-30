package co.edu.umanizales;

import co.edu.umanizales.controller.FactorialController;

public class Main {
    public static void main(String[] args) {
        FactorialController controller = new FactorialController();
        try {
            controller.processNumbers();
        } finally {
            controller.closeScanner();
        }
    }
}
