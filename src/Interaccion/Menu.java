package Interaccion;

import dto.Automovil;
import dto.Propietario;
import Gestion.GestionAutomovil;
import java.util.Scanner;

public class Menu {
    private GestionAutomovil gestion;
    private Scanner scanner;

    public Menu() {
        this.gestion = new GestionAutomovil();
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        while (true) {
            System.out.println("\ntrabajo 1");
            System.out.println("1. Agregar automóvil");
            System.out.println("2. Listar automóviles");
            System.out.println("3. Registrar venta");
            System.out.println("4. Salir");
            System.out.print("Seleccione: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    agregarAutomovil();
                    break;
                case 2:
                    listarAutomoviles();
                    break;
                case 3:
                    registrarVenta();
                    break;
                case 4:
                    System.out.println("adios");
                    return;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private void agregarAutomovil() {
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        Automovil auto = new Automovil(marca, modelo);
        if (gestion.agregarAutomovil(auto)) {
            System.out.println("Automóvil agregado exitosamente");
        }
    }

    private void listarAutomoviles() {
        System.out.println("\nLista de Automóviles");
        gestion.listarAutomoviles();
    }

    private void registrarVenta() {
        System.out.print("Marca del automóvil: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo del automóvil: ");
        String modelo = scanner.nextLine();

        Automovil auto = gestion.buscarAutomovil(marca, modelo);
        if (auto == null) {
            System.out.println("Automóvil no encontrado");
            return;
        }

        System.out.print("Cédula propietario: ");
        String cedula = scanner.nextLine();
        System.out.print("Teléfono propietario: ");
        String telefono = scanner.nextLine();
        System.out.print("Residencia propietario: ");
        String residencia = scanner.nextLine();
        System.out.print("Fecha de venta (dd/mm/aaaa): ");
        String fecha = scanner.nextLine();

        Propietario propietario = new Propietario(cedula, telefono, residencia);

        if (gestion.registrarVenta(auto, propietario, fecha)) {
            System.out.println("Venta registrada exitosamente");
        } else {
            System.out.println("El automóvil ya está vendido");
        }
    }
}
