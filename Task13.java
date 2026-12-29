public class Task13 {
    public static void main(String[] args) {
        Car carKo = new Car();
        carKo.make ="Toyota";
        carKo.model ="Camry";
        carKo.year = 2022;
        carKo.numberOfDoors =4;

        carKo.displayInfo();
       
        Car carKo2 = new Car();
        carKo2.make ="Honda";
        carKo2.model ="Civic";
        carKo2.year = 2021;
        carKo2.numberOfDoors =4;

        carKo2.displayInfo();

        Car carKo3 = new Car();
        carKo3.make ="Ford";
        carKo3.model ="Mustang";
        carKo3.year = 2020;
        carKo3.numberOfDoors =2;
       
        carKo3.displayInfo();
    }
}

class Vehicle {
    String make;
    String model;
    int year;
}

class Car extends Vehicle {
    int numberOfDoors;

    void displayInfo() {
        System.out.println("\nMake: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Number of Doors: " + numberOfDoors + "\n");

    }
}