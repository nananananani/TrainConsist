import java.util.ArrayList;
import java.util.List;
public class TrainConsist {
    private static List<String> passengerBogies = new ArrayList<>();

    public static void main(String[] args) {
        // UC1: Initialize Train and Display Consist Summary

        System.out.println("=== Train Consist Management App ===");
        System.out.println("Initializing system...");
        List<Object> trainConsist = new ArrayList<>();
        System.out.println("Status: Train initialized.");
        System.out.println("Current Bogie Count: " + trainConsist.size());

        System.out.println("\nReady for further operations...");
        System.out.println("------------------------------------");
        uc2();
    }
    public static void uc2() {
        System.out.println("=== UC2: Passenger Bogie Operations ===");

        // 1. Adding bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");
        System.out.println("Adding bogies: Sleeper, AC Chair, First Class");
        System.out.println("Current Consist: " + passengerBogies);

        // 2. Removing a bogie
        String toRemove = "AC Chair";
        passengerBogies.remove(toRemove);
        System.out.println("\nRemoving bogie: " + toRemove);
        System.out.println("Updated Consist: " + passengerBogies);

        // 3. Checking existence
        String toCheck = "Sleeper";
        boolean exists = passengerBogies.contains(toCheck);
        System.out.println("\nChecking if '" + toCheck + "' exists in consist...");
        System.out.println("Result: " + (exists ? "Exists" : "Not Found"));

        // 4. Final state for UC2
        System.out.println("\nFinal Bogie Count: " + passengerBogies.size());
        System.out.println("Final Consist State: " + passengerBogies);
        System.out.println("------------------------------------\n");
    }
}