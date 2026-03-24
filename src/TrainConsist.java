import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList; // Added for UC4
import java.util.List;
import java.util.Set;
public class TrainConsist {
    private static List<String> passengerBogies = new ArrayList<>();
    private static Set<String> bogieIds = new HashSet<>();
    private static LinkedList<String> trainChain = new LinkedList<>();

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
        uc3();
        uc4();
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
    public static void uc3() {
        System.out.println("=== UC3: Unique Bogie ID Tracking ===");

        // 1. Adding Bogie IDs (including an intentional duplicate)
        System.out.println("Registering Bogie IDs: BG101, BG102, BG101 (duplicate), BG103");

        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG101"); // This duplicate will be automatically ignored
        bogieIds.add("BG103");

        // 2. Display the Set
        // Notice that "BG101" appears only once and the order may vary from insertion.
        System.out.println("Registered Unique IDs: " + bogieIds);

        // 3. Verification of size
        System.out.println("Total Unique Bogies Registered: " + bogieIds.size());

        if (bogieIds.size() < 4) {
            System.out.println("System Note: Duplicate IDs were detected and filtered automatically.");
        }

        System.out.println("------------------------------------\n");
    }
    public static void uc4() {
        System.out.println("=== UC4: Ordered Train Chaining (LinkedList) ===");

        // 1. Initial Chaining (addLast is the default for a train growing backwards)
        trainChain.add("Engine");
        trainChain.add("Sleeper");
        trainChain.add("AC");
        trainChain.add("Cargo");
        trainChain.addLast("Guard"); // Explicitly adding to the end

        System.out.println("Initial Chain: " + trainChain);

        // 2. Inserting in the middle (Pantry Car at position 2)
        // LinkedList handles this by updating pointers, not shifting the whole array
        System.out.println("Action: Inserting 'Pantry Car' at index 2...");
        trainChain.add(2, "Pantry Car");
        System.out.println("Updated Chain: " + trainChain);

        // 3. Removing from ends (Detach Engine and Guard for maintenance)
        System.out.println("Action: Detaching first and last units...");
        String detachedFirst = trainChain.removeFirst();
        String detachedLast = trainChain.removeLast();

        System.out.println("Detached: " + detachedFirst + " and " + detachedLast);

        // 4. Final state display
        System.out.println("Final Ordered Consist: " + trainChain);
        System.out.println("Current length: " + trainChain.size() + " units.");
        System.out.println("------------------------------------\n");
    }
}