package org.example;
public class SubscribersPassenger extends Passenger{
    final private double discount = 0.5; // set value as final


    //Cons
    public SubscribersPassenger(){}
    public SubscribersPassenger(String name, int id, Car reversedCar, double cost) {
        super(name, id, reversedCar, cost);
    }


    //Create two overriding methods to calculate trip cost and throw if Capacity reached the max and print the cost
    @Override
    public void reversedCar(Car car1) {

        if (car1.getMacCapacity() == 0) {
            throw new IllegalStateException("Car " + car1.getCode() + " is full");
        }

        double tripCost = car1.getRoute().getPrice() -
                (car1.getRoute().getPrice() * discount);
        setCost(tripCost);
        car1.getCarPassenger().add(this);
        setReversedCar(car1);
        car1.setMacCapacity(car1.getMacCapacity() - 1);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\n\nThe Total Cost Of Subscribers Before Discount = "+getReversedCar().getRoute().getPrice()+" SAR"+
                "\nThe Total Cost Of Subscribers After Discount = "+getCost()+" SAR";
    }
}