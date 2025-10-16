package dto;

public class Propietario {
    private String cedula;
    private String telefono;
    private String residencia;

    public Propietario(String cedula, String telefono, String residencia) {
        this.cedula = cedula;
        this.telefono = telefono;
        this.residencia = residencia;
    }

    public String obtenerCedula() {
        return cedula;
    }

    public void modificarCedula(String cedula) {
        this.cedula = cedula;
    }

    public String obtenerTelefono() {
        return telefono;
    }

    public void modificarTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String obtenerResidencia() {
        return residencia;
    }

    public void modificarResidencia(String residencia) {
        this.residencia = residencia;
    }
}
