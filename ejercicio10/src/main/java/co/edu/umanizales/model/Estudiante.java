package co.edu.umanizales.model;

public class Estudiante {
    private String cedula;
    private int sexo;        // 1 - Masculino, 2 - Femenino
    private boolean trabaja;  // true - Si trabaja, false - No trabaja
    private int sueldo;      // Solo aplica si trabaja

    public Estudiante(String cedula, int sexo, boolean trabaja, int sueldo) {
        this.cedula = cedula;
        this.sexo = sexo;
        this.trabaja = trabaja;
        this.sueldo = trabaja ? sueldo : 0;
    }

    // Getters y Setters
    public String getCedula() {
        return cedula;
    }

    public int getSexo() {
        return sexo;
    }

    public boolean isTrabaja() {
        return trabaja;
    }

    public int getSueldo() {
        return sueldo;
    }

    public String getSexoString() {
        return sexo == 1 ? "Masculino" : "Femenino";
    }

    public String getTrabajaString() {
        return trabaja ? "Sí" : "No";
    }
}
