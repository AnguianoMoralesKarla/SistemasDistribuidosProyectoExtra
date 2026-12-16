
package com.astronet.gateway;

import com.astronet.common.astronetRemote;
import com.astronet.planet.PlanetService;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class GatewayImpl extends UnicastRemoteObject
        implements astronetRemote {

    private final PlanetService planetService;

    public GatewayImpl() throws RemoteException {
        super();

        try {
            Registry registry =
                    LocateRegistry.getRegistry("", 1100);

            planetService =
                    (PlanetService) registry.lookup("PlanetService");

        } catch (Exception e) {
            throw new RemoteException(
                    "Error al conectar con PlanetService.", e);
        }
    }

    @Override
    public String ping() throws RemoteException {
        return "AstroNet Gateway esta funcionando correctamente.";
    }

    @Override
    public String searchPlanet(String planetName)
            throws RemoteException {
        return planetService.searchPlanet(planetName);
    }

    @Override
    public String comparePlanets(String planetOne, String planetTwo)
            throws RemoteException {
        return planetService.comparePlanets(planetOne, planetTwo);
    }
}
