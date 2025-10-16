package Gestion;

import dto.Automovil;

import java.util.ArrayList;
import dto.Propietario;
public class GestionAutomovil {
        private ArrayList<Automovil> automoviles = new ArrayList<>();

    public boolean agregarAutomovil(Automovil auto) {
        return automoviles.add(auto);
    }

    public void listarAutomoviles() {
        for (Automovil auto : automoviles) {
            System.out.println(
                    "Marca: " + auto.obtenerMarca() +
                            "Modelo: " + auto.obtenerModelo() +
                            "Estado: " + auto.obtenerEstado()
            );
        }
    }

    public Automovil buscarAutomovil(String marca, String modelo) {
        for (Automovil auto : automoviles) {
            if (auto.obtenerMarca().equals(marca) && auto.obtenerModelo().equals(modelo)) {
                return auto;
            }
        }
        return null;
    }

    public boolean registrarVenta(Automovil auto, Propietario propietario, String fecha) {
        if (auto.obtenerEstado().equals("Disponible")) {
            auto.modificarEstado("Vendido");
            auto.modificarPropietario(propietario);
            auto.modificarFechaVenta(fecha);
            return true;
        }
        return false;
    }

    public ArrayList<Automovil> obtenerAutomoviles() {
        return automoviles;
    }
}

