package com.edu.uptc.handlingparking.view;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

import com.edu.uptc.handlingparking.controller.ParkingController;
import com.edu.uptc.handlingparking.enums.TypeVehicle;
import com.edu.uptc.handlingparking.model.Vehicle;

public class View {

    private ParkingController controller = new ParkingController(10);
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        System.out.println("=== SISTEMA DE PARQUEADERO ===");
        if (!login()) {
            System.out.println("Ingreso inválidas. Cerrando...");
            return;
        }

        boolean bandera = true;
        int opcion;
        while (bandera) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Registrar vehículo");
            System.out.println("2 - Eliminar vehículo");
            System.out.println("3 - Modificar vehículo");
            System.out.println("4 - Buscar vehículo por placa");
            System.out.println("5 - Registrar entrada de vehículo");
            System.out.println("6 - Registrar salida de vehículo");
            System.out.println("7 - Listar vehículos");
            System.out.println("8 - Listar registros de parqueo");
            System.out.println("9 - Reporte: vehículos ingresados en un día");
            System.out.println("10 - Reporte: total recaudado en un día");
            System.out.println("0 - Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> registrarVehiculo();
                case 2 -> eliminarVehiculo();
                case 3 -> modificarVehiculo();
                case 4 -> buscarVehiculo();
                case 5 -> registrarEntrada();
                case 6 -> registrarSalida();
                case 7 -> listarVehiculos();
                case 8 -> listarRegistros();
                case 9 -> reporteVehiculosDia();
                case 10 -> reporteTotalDia();
                case 0 -> {
                    bandera = false;
                    System.out.println("Saliendo...");
                }
                default -> System.out.println("Opción no válida");
            }
        }
    }

    private boolean login() {
        System.out.print("Usuario (admin): ");
        String user = sc.nextLine();
        System.out.print("Contraseña (1234): ");
        String pass = sc.nextLine();
        return controller.login(user, pass);
    }

    private void registrarVehiculo() {
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        System.out.print("Tipo (CARRO, MOTO, BICICLETA): ");
        TypeVehicle tipo = TypeVehicle.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Propietario: ");
        String owner = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Color: ");
        String color = sc.nextLine();

        Vehicle v = new Vehicle(placa, tipo, owner, modelo, color, 0);
        boolean ok = controller.addVehicle(v);
        System.out.println(ok ? "Vehículo registrado con éxito." : "Error: placa ya existe.");
    }

    private void eliminarVehiculo() {
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        boolean ok = controller.deleteVehicle(placa);
        System.out.println(ok ? "Vehículo eliminado." : "No se encontró.");
    }

    private void modificarVehiculo() {
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        Vehicle v = controller.findVehicle(placa);
        if (v == null) {
            System.out.println("No existe ese vehículo.");
            return;
        }
        System.out.print("Nuevo propietario: ");
        String owner = sc.nextLine();
        System.out.print("Nuevo modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Nuevo color: ");
        String color = sc.nextLine();
        System.out.print("Nuevo tipo (CARRO, MOTO, BICICLETA): ");
        TypeVehicle tipo = TypeVehicle.valueOf(sc.nextLine().toUpperCase());

        Vehicle nuevo = new Vehicle(placa, tipo, owner, modelo, color, 0);
        boolean ok = controller.updateVehicle(nuevo);
        System.out.println(ok ? "Vehículo actualizado." : "Error al actualizar.");
    }

    private void buscarVehiculo() {
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        Vehicle v = controller.findVehicle(placa);
        System.out.println(v != null ? v : "Vehículo no encontrado.");
    }

    private void registrarEntrada() {
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        boolean ok = controller.parkVehicle(placa, LocalDateTime.now());
        System.out.println(ok ? "Entrada registrada." : "Error: sin cupo o vehículo no existe.");
    }

    private void registrarSalida() {
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        boolean ok = controller.departVehicle(placa, LocalDateTime.now());
        System.out.println(ok ? "Salida registrada." : "Error al registrar salida.");
    }

    private void listarVehiculos() {
        controller.listVehicles().forEach(System.out::println);
    }

    private void listarRegistros() {
        controller.listRecords().forEach(System.out::println);
    }

    private void reporteVehiculosDia() {
        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        long cantidad = controller.vehiclesEnteredOnDay(fecha);
        System.out.println("Vehículos ingresados en " + fecha + ": " + cantidad);
    }

    private void reporteTotalDia() {
        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        double total = controller.totalCollectedOnDay(fecha);
        System.out.println("Total recaudado en " + fecha + ": " + total);
    }
}
