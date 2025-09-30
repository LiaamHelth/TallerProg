package co.edu.umanizales;

import co.edu.umanizales.controller.EncuestaController;

public class Main {
    public static void main(String[] args) {
        EncuestaController controller = new EncuestaController();
        try {
            controller.iniciarEncuesta();
        } finally {
            controller.closeScanner();
        }
    }
}
