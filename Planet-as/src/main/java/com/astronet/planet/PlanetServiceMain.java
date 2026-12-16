package com.astronet.planet;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class PlanetServiceMain {

    public static void main(String[] args){
        try { 
            System.setProperty("java.rmi.server.hostname", "localhost");

            Registry registry = LocateRegistry.createRegistry(1100);

            PlanetServiceImpl planetService = new PlanetServiceImpl();
            registry.rebind("PlanetService", planetService);

            System.out.println("ASTRONET PLANET SERVICE");
            System.out.println("==========================================");
            System.out.println("El servidor fue iniciado correctamente");
            System.out.println("Puerto: 1100");
            System.out.println("Esperando Clientes...");
            System.out.println("==========================================");
        } catch (Exception e) {
            System.out.println("Error al iniciar el Planet Service: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
}
