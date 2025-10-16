package dto;

public class Automovil {
    private String marca;
    private String modelo;
    private String estado; // "Disponible" o "Vendido"
    private Propietario propietario;
    private String fechaVenta;

    public Automovil(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.estado = "Disponible";
        this.propietario = null;


    }

    public String obtenerMarca() {
        return marca;
    }

    public void modificarMarca(String marca) {
        this.marca = marca;
    }

    public String obtenerModelo() {
        return modelo;
    }

    public void modificarModelo(String modelo) {
        this.modelo = modelo;
    }

    public String obtenerEstado() {
        return estado;
    }

    public void modificarEstado(String estado) {
        this.estado = estado;
    }

    public Propietario obtenerPropietario() {
        return propietario;
    }

    public void modificarPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public String obtenerFechaVenta() {
        return fechaVenta;
    }

    public void modificarFechaVenta(String fechaVenta) {
        this.fechaVenta = fechaVenta;

    }
}

