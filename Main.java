
// A class is a blueprint used to create objects.
class Aircraft {

    String model;
    int aircraftNumber;
    boolean operational;

    // Constructor assigns information to each object.
    Aircraft(String model, int aircraftNumber,
            boolean operational) {

        this.model = model;
        this.aircraftNumber = aircraftNumber;
        this.operational = operational;
    }

    // Method displays the information of each object.
    void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Aircraft Number: " + aircraftNumber);
        System.out.println("Operational: " + operational);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        // Create two separate objects from the Aircraft class.
        Aircraft aircraft1 = new Aircraft("MH-60R", 101, true);
        Aircraft aircraft2 = new Aircraft("MH-60S", 202, false);

        // Each object contains its own information.
        aircraft1.displayInfo();
        aircraft2.displayInfo();
    }
}