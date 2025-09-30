package co.edu.umanizales.service;

import co.edu.umanizales.model.Estudiante;

public class EncuestaService {
    private Estudiante[] estudiantes;
    private int cantidad;
    private final int MAX_ESTUDIANTES = 50;

    public EncuestaService() {
        this.estudiantes = new Estudiante[MAX_ESTUDIANTES];
        this.cantidad = 0;
    }

    public void agregarEstudiante(Estudiante estudiante) {
        if (cantidad < MAX_ESTUDIANTES) {
            estudiantes[cantidad++] = estudiante;
        }
    }

    public int getCantidadHombres() {
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getSexo() == 1) {
                contador++;
            }
        }
        return contador;
    }

    public int getCantidadMujeres() {
        return cantidad - getCantidadHombres();
    }

    public double getPorcentajeHombres() {
        return cantidad > 0 ? (getCantidadHombres() * 100.0) / cantidad : 0;
    }

    public double getPorcentajeMujeres() {
        return cantidad > 0 ? (getCantidadMujeres() * 100.0) / cantidad : 0;
    }

    public double getPorcentajeHombresTrabajan() {
        int hombres = getCantidadHombres();
        if (hombres == 0) return 0;
        
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getSexo() == 1 && estudiantes[i].isTrabaja()) {
                contador++;
            }
        }
        return (contador * 100.0) / hombres;
    }

    public double getSueldoPromedioHombresTrabajan() {
        double suma = 0;
        int contador = 0;
        
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getSexo() == 1 && estudiantes[i].isTrabaja()) {
                suma += estudiantes[i].getSueldo();
                contador++;
            }
        }
        return contador > 0 ? suma / contador : 0;
    }

    public double getPorcentajeMujeresTrabajan() {
        int mujeres = getCantidadMujeres();
        if (mujeres == 0) return 0;
        
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getSexo() == 2 && estudiantes[i].isTrabaja()) {
                contador++;
            }
        }
        return (contador * 100.0) / mujeres;
    }

    public double getSueldoPromedioMujeresTrabajan() {
        double suma = 0;
        int contador = 0;
        
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getSexo() == 2 && estudiantes[i].isTrabaja()) {
                suma += estudiantes[i].getSueldo();
                contador++;
            }
        }
        return contador > 0 ? suma / contador : 0;
    }

    public Estudiante[] getEstudiantes() {
        return estudiantes;
    }

    public int getCantidad() {
        return cantidad;
    }
}
