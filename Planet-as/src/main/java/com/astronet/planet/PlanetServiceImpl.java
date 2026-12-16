package com.astronet.planet;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class PlanetServiceImpl extends UnicastRemoteObject implements PlanetService {
    private final NasaApiClient nasaApiClient;

    public PlanetServiceImpl() throws RemoteException {
        super();
        this.nasaApiClient = new NasaApiClient();
    }

    @Override 
    public String searchPlanet(String planetName) throws RemoteException {
        try {
            return nasaApiClient.searchPlanet(planetName);
        } catch (Exception e) {
            return "Error al consultar NASA: " + e.getMessage();
        }
    }

    @Override
    public String comparePlanets(String planetOne, String planetTwo) throws RemoteException {
        try {
            String resultOne = nasaApiClient.searchPlanet(planetOne);
            String resultTwo = nasaApiClient.searchPlanet(planetTwo);

            return "===== COMPARACION DE EXOPLANETAS =====\n" +
                    "Planeta 1: " + planetOne + "\n" + resultOne + "\n\n" +
                    "Planeta 2: " + planetTwo + "\n" + resultTwo;
        }catch (Exception e) {
            return "Error al comparar planetas: " + e.getMessage();
        }
    }
    
}
