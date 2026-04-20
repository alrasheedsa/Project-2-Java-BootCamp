package org.example;
public class NonSubscribersPassenger extends Passenger {
    private boolean coupon; //chech if True or false
    final private double discount = 0.1; // Final value of discount

    //Cons
    public NonSubscribersPassenger(){}
    public NonSubscribersPassenger(String name, int id, Car reversedCar, double cost, boolean coupon) {
        super(name, id, reversedCar, cost);
        this.coupon = coupon;
    }

    public boolean isCoupon() {
        return coupon;
    }


    //Create two overriding methods to calculate trip cost and throw if Capacity reached the max and print the cost
    @Override
    public void reversedCar(Car car1) {

        if (car1.getMacCapacity() == 0) {
            throw new IllegalStateException("Car " + car1.getCode() + " is full");
        }

        double tripCost;
        if (isCoupon()) {
            tripCost = car1.getRoute().getPrice() -
                    (car1.getRoute().getPrice() * discount);
        } else
        {
            tripCost = car1.getRoute().getPrice();
        }

        setCost(tripCost);
        car1.getCarPassenger().add(this);
        setReversedCar(car1);
        car1.setMacCapacity(car1.getMacCapacity() - 1);
    }

    @Override
    public String toString(){
        if (isCoupon()){
            return super.toString()+"\n\nTotal Cost Of Non-Subscribers has Coupon Before Discount = "+getReversedCar().getRoute().getPrice()+" SAR"+
                                    "\nThe Total Cost Of Non-Subscribers After Discount = "+getCost()+" SAR";
        }
        else {
            return super.toString()+"\n\nTotal Cost Of Non-Subscribers Without Coupon = "+getCost()+" SAR";}
    }
}