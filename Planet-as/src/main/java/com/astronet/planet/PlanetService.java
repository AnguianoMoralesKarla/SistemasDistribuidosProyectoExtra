package com.astronet.planet;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface PlanetService extends Remote {

    String searchPlanet(String planetName) throws RemoteException;

    String comparePlanets(String planetOne, String planetTwo)
            throws RemoteException;
}
