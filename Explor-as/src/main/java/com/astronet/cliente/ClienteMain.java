package com.astronet.cliente;

import com.astronet.common.astronetRemote;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ClienteMain {

    public static void main(String[] args) {

        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            astronetRemote gateway = (astronetRemote) registry.lookup("AstroNetGateway");

            Scanner scanner = new Scanner(System.in);
            int option;

            do {
                System.out.println("\nBienvenido al cliente de ASTRONET");
                System.out.println("==========================================");
                System.out.println("1. Buscar planeta");
                System.out.println("2. Comparar planetas");
                System.out.println("3. Salir");
                System.out.print("Seleccione una opción: ");

                option = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer

                switch (option) {

                    case 1:
                        System.out.print("Ingrese el nombre del exoplaneta: ");
                        String planetName = scanner.nextLine();

                        System.out.println("\nConsultando NASA...");
                        System.out.println(gateway.searchPlanet(planetName));
                        break;

                    case 2:
                        System.out.print("Ingrese el nombre del primer planeta: ");
                        String planetOne = scanner.nextLine();

                        System.out.print("Ingrese el nombre del segundo planeta: ");
                        String planetTwo = scanner.nextLine();

                        System.out.println("\nComparando exoplanetas...");
                        System.out.println(gateway.comparePlanets(planetOne, planetTwo));
                        break;

                    case 3:
                        System.out.println("Saliendo del cliente...");
                        break;

                    default:
                        System.out.println("Opción inválida. Por favor, intente nuevamente.");
                        break;
                }

            } while (option != 3);

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error al conectar con el Gateway: " + e.getMessage());
            e.printStackTrace();
        }
    }
}