package org.example;
public abstract class Passenger {
    private String name;
    private int id;
    private Car reversedCar;
    private double cost;

    //Cons
    public Passenger(){}
    public Passenger(String name, int id, Car reversedCar, double cost) {
        this.name = name;
        this.id = id;
        this.reversedCar = reversedCar;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Car getReversedCar() {
        return reversedCar;
    }

    public void setReversedCar(Car reversedCar) {
        this.reversedCar = reversedCar;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    //Abstract methiod and overriding
    abstract void reversedCar(Car car1);

    @Override
    public String toString() {
        return "\n****Trip Info**** "+
               "\nPassenger : "+getName()+
               "\nID : "+getId()+
               "\nCar Code : "+getReversedCar().getCode()+
               "\nRoute : "+getReversedCar().getRoute().getPickupAddress()+" -> "+getReversedCar().getRoute().getDestinationAddress();

    }
}
