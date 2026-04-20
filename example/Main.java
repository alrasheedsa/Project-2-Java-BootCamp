package org.example;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Create routes
        Route r1 = new Route("Al-Malqa", "Hittin", 30);
        Route r2 = new Route("Jeddah", "Makkah", 500);
        Route r3 = new Route("Al-Madina", "Abha", 405);

        // Store passengers
        ArrayList<Passenger> passengers1 = new ArrayList<>();
        ArrayList<Passenger> passengers2 = new ArrayList<>();
        ArrayList<Passenger> passengers3 = new ArrayList<>();

        // Create cars
        Car c1 = new Car(passengers1, "928EQ82", r1, 2);
        Car c2 = new Car(passengers2, "7252TFW", r2, 2);
        Car c3 = new Car(passengers3, "5TR7272", r3, 0); // throw exception

        try {
            // Subscribers
            SubscribersPassenger sb1 = new SubscribersPassenger("Ahmed", 11028736, null, 0);
            SubscribersPassenger sb2 = new SubscribersPassenger("Maha", 11021826, null, 0);
            SubscribersPassenger sb3 = new SubscribersPassenger("Anas", 117239, null, 0);

            sb1.reversedCar(c1);
            sb2.reversedCar(c2);

            // Exception
            sb3.reversedCar(c3);

            System.out.println(sb1);
            System.out.println(sb2);

        } catch (Exception e) {
            System.out.println("\nException: " + e.getMessage());
        }

        try {
            // Non-Subscribers
            NonSubscribersPassenger nonSb1 =
                    new NonSubscribersPassenger("Saad", 1293762, null, 0, false);

            NonSubscribersPassenger nonSb2 =
                    new NonSubscribersPassenger("Omar", 1283732, null, 0, true);

            nonSb1.reversedCar(c1);
            nonSb2.reversedCar(c2);

            System.out.println(nonSb1);
            System.out.println(nonSb2);

        } catch (Exception e) {
            System.out.println("\nException: " + e.getMessage());
        }

        // Print passengers in each car
        System.out.println("\nCar 1 Passengers");
        for (Passenger p : c1.getCarPassenger()) {
            System.out.println(p);
        }

        System.out.println("\nCar 2 Passengers ");
        for (Passenger p : c2.getCarPassenger()) {
            System.out.println(p);
        }
    }
}