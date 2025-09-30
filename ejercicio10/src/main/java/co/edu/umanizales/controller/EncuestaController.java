package co.edu.umanizales.controller;

import co.edu.umanizales.model.Estudiante;
import co.edu.umanizales.service.EncuestaService;

import java.util.Scanner;

public class EncuestaController {
    private final Scanner scanner;
    private final EncuestaService encuestaService;

    public EncuestaController() {
        this.scanner = new Scanner(System.in);
        this.encuestaService = new EncuestaService();
    }

    public void iniciarEncuesta() {
        System.out.println("=== ENCUESTA UNIVERSITARIA ===");
        System.out.print("Ingrese la cantidad de estudiantes a encuestar (máximo 50): ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        // Validar cantidad
        if (cantidad <= 0 || cantidad > 50) {
            System.out.println("Cantidad inválida. Debe estar entre 1 y 50.");
            return;
        }

        // Capturar datos de los estudiantes
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nEstudiante #" + (i + 1));
            
            System.out.print("Cédula: ");
            String cedula = scanner.nextLine();
            
            int sexo;
            do {
                System.out.print("Sexo (1 - Masculino, 2 - Femenino): ");
                sexo = scanner.nextInt();
            } while (sexo != 1 && sexo != 2);
            
            int trabaja;
            do {
                System.out.print("¿Trabaja? (1 - Sí, 2 - No): ");
                trabaja = scanner.nextInt();
            } while (trabaja != 1 && trabaja != 2);
            
            int sueldo = 0;
            if (trabaja == 1) {
                System.out.print("Sueldo mensual: ");
                sueldo = scanner.nextInt();
            }
            
            scanner.nextLine(); // Limpiar buffer
            
            // Crear y agregar estudiante
            Estudiante estudiante = new Estudiante(cedula, sexo, trabaja == 1, sueldo);
            encuestaService.agregarEstudiante(estudiante);
        }
        
        // Mostrar resultados
        mostrarResultados();
    }
    
    private void mostrarResultados() {
        System.out.println("\n=== RESULTADOS DE LA ENCUESTA ===");
        System.out.printf("Porcentaje de hombres: %.2f%%\n", encuestaService.getPorcentajeHombres());
        System.out.printf("Porcentaje de mujeres: %.2f%%\n", encuestaService.getPorcentajeMujeres());
        
        System.out.println("\n--- Hombres que trabajan ---");
        System.out.printf("Porcentaje: %.2f%%\n", encuestaService.getPorcentajeHombresTrabajan());
        System.out.printf("Sueldo promedio: $%,.2f\n", encuestaService.getSueldoPromedioHombresTrabajan());
        
        System.out.println("\n--- Mujeres que trabajan ---");
        System.out.printf("Porcentaje: %.2f%%\n", encuestaService.getPorcentajeMujeresTrabajan());
        System.out.printf("Sueldo promedio: $%,.2f\n", encuestaService.getSueldoPromedioMujeresTrabajan());
    }
    
    public void closeScanner() {
        scanner.close();
    }
}
