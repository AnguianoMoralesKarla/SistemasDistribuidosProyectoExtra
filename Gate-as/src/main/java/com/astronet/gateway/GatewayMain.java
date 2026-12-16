package com.astronet.gateway;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class GatewayMain {
    public static void main(String[]args){
        try {
            System.setProperty("java.rmi.server.hostname", "localhost");

            Registry registry = LocateRegistry.createRegistry(1099);

            GatewayImpl gateway = new GatewayImpl();
            registry.rebind("AstroNetGateway",gateway);

            System.out.println("ASTRONET GATEWAY");
            System.out.println("==========================================");
            System.out.println("El servidor fue iniciado correctamente");
            System.out.println("Puerto: 1099");
            System.out.println("Esperando Clientes...");
            System.out.println("==========================================");
        } catch (Exception e) {
            System.out.println("Error al iniciar el Gateway: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
