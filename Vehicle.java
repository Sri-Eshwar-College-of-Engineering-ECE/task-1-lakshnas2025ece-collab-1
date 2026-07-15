abstract class Vehicle {
    private String vehicleNumber;
    private String modelName;
    private double rentalRatePerDay;
    private int rentalDays;

    public Vehicle(String vehicleNumber, String modelName, double rentalRatePerDay, int rentalDays) {
        this.vehicleNumber = vehicleNumber;
        this.modelName = modelName;
        this.rentalRatePerDay = rentalRatePerDay;
        this.rentalDays = rentalDays;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getModelName() {
        return modelName;
    }

    public double getRentalRatePerDay() {
        return rentalRatePerDay;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public void setRentalRatePerDay(double rentalRatePerDay) {
        this.rentalRatePerDay = rentalRatePerDay;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    abstract double calculateRentalCost();

    abstract void displayVehicleDetails();
}

class Car extends Vehicle {
    public Car(String number, String model, double rate, int days) {
        super(number, model, rate, days);
    }

    double calculateRentalCost() {
        return (getRentalRatePerDay() * getRentalDays()) + 500;
    }

    void displayVehicleDetails() {
        System.out.println("Car - " + getVehicleNumber() + " " + getModelName());
    }
}

class Bike extends Vehicle {
    public Bike(String number, String model, double rate, int days) {
        super(number, model, rate, days);
    }

    double calculateRentalCost() {
        return (getRentalRatePerDay() * getRentalDays()) + 100;
    }

    void displayVehicleDetails() {
        System.out.println("Bike - " + getVehicleNumber() + " " + getModelName());
    }
}

class Bus extends Vehicle {
    public Bus(String number, String model, double rate, int days) {
        super(number, model, rate, days);
    }

    double calculateRentalCost() {
        return (getRentalRatePerDay() * getRentalDays()) + (800 * getRentalDays());
    }

    void displayVehicleDetails() {
        System.out.println("Bus - " + getVehicleNumber() + " " + getModelName());
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Vehicle[] v = {
                new Car("TN01", "Swift", 1500, 3),
                new Car("TN02", "Baleno", 1800, 2),
                new Bike("TN03", "Apache", 500, 4),
                new Bike("TN04", "Pulsar", 600, 2),
                new Bus("TN05", "Volvo", 4000, 3),
                new Bus("TN06", "Ashok", 3500, 2)
        };

        double total = 0;
        double max = 0;
        Vehicle highest = null;

        for (Vehicle x : v) {
            x.displayVehicleDetails();
            double cost = x.calculateRentalCost();
            System.out.println("Rental Cost = " + cost);
            System.out.println();

            total += cost;

            if (cost > max) {
                max = cost;
                highest = x;
            }
        }

        System.out.println("Total Rental Collection = " + total);

        System.out.println("\nHighest Rental Income Vehicle:");
        highest.displayVehicleDetails();
        System.out.println("Rental = " + max);
    }
}