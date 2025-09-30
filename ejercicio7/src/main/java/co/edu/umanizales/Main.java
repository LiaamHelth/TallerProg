package co.edu.umanizales;

import co.edu.umanizales.controller.NumberController;

public class Main {
    public static void main(String[] args) {
        NumberController controller = new NumberController();
        try {
            controller.processNumbers();
        } finally {
            controller.closeScanner();
        }
    }
}
