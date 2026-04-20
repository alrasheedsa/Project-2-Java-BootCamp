package org.example;
import java.util.ArrayList;
public class Car {
    private String code;
    private Route route;
    private ArrayList<Passenger> carPassenger;
    private int macCapacity;


    //Cons
    public Car(){}
    public Car(ArrayList<Passenger> carPassenger, String code, Route route, int macCapacity) {
        this.carPassenger = carPassenger;
        this.code = code;
        this.route = route;
        this.macCapacity = macCapacity;
    }

    //Setters and getters
    public ArrayList<Passenger> getCarPassenger() {
        return carPassenger;
    }

    public void setCarPassenger(ArrayList<Passenger> carPassenger) {
        this.carPassenger = carPassenger;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public int getMacCapacity() {
        return macCapacity;
    }

    public void setMacCapacity(int macCapacity) {
        this.macCapacity = macCapacity;
    }
}
