package com.astronet.common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface astronetRemote extends Remote {
    String ping() throws RemoteException;

    String searchPlanet(String planetName) throws RemoteException;
    String comparePlanets(String planetOne, String planetTwo) throws RemoteException;
}