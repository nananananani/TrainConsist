import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

class Bogie {
    String type;
    int capacity;
    String cargo;

    // Updated Constructor for UC14
    public Bogie(String type, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than zero for " + type);
        }
        this.type = type;
        this.capacity = capacity;
        this.cargo = "Passengers";
    }

    // Constructor for Goods Bogies
    public Bogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
        this.capacity = 0;
    }

    @Override
    public String toString() {
        return type + " (" + capacity + " seats)";
    }
}
// UC14: Custom Exception Class
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}
public class TrainConsist {
    // Shared data structures for UC2 - UC6
    private static List<String> passengerBogies = new ArrayList<>();
    private static Set<String> bogieIds = new HashSet<>();
    private static LinkedList<String> trainChain = new LinkedList<>();
    private static Set<String> trainFormation = new LinkedHashSet<>();
    private static Map<String, Integer> bogieCapacities = new HashMap<>();

    public static void main(String[] args) throws InvalidCapacityException{
        // UC1: Initialize System
        System.out.println("=== Train Consist Management App ===");
        System.out.println("Initializing system...");
        System.out.println("Status: Train system online.");
        System.out.println("------------------------------------");

        // Execute all Use Cases
        addPassengerBogiesToTrain(); // UC2
        trackUniqueBogieIDs();        // UC3
        maintainOrderedBogieIDs();    // UC4
        preserveInsertionOrder();     // UC5
        mapBogietoCapacity();         // UC6
        sortBogiesbyCapacity();       // UC7
        filterPassengerBogies();      // UC8
        groupBogiesByType();          //UC9
        countTotalSeats();            //UC10
        validateTrainData();          //UC11
        checkSafetyCompliance();      //UC12
        comparePerformance();         //UC13
        handleInvalidCapacity();      //UC14
    }

    // UC2: Basic List Operations
    public static void addPassengerBogiesToTrain() throws InvalidCapacityException{
        System.out.println("=== UC2: Passenger Bogie Operations ===");
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        passengerBogies.remove("AC Chair");

        System.out.println("Current Consist: " + passengerBogies);
        System.out.println("Checking 'Sleeper': " + passengerBogies.contains("Sleeper"));
        System.out.println("------------------------------------\n");
    }

    // UC3: Unique IDs (HashSet)
    public static void trackUniqueBogieIDs() throws InvalidCapacityException {
        System.out.println("=== UC3: Unique Bogie ID Tracking ===");
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG101"); // Duplicate - ignored
        System.out.println("Registered Unique IDs: " + bogieIds);
        System.out.println("------------------------------------\n");
    }

    // UC4: Chaining (LinkedList)
    public static void maintainOrderedBogieIDs() throws InvalidCapacityException {
        System.out.println("=== UC4: Ordered Train Chaining (LinkedList) ===");
        trainChain.add("Engine");
        trainChain.add("Sleeper");
        trainChain.addLast("Guard");
        trainChain.add(1, "Pantry Car");
        System.out.println("Train Chain: " + trainChain);
        System.out.println("------------------------------------\n");
    }

    // UC5: Insertion Order (LinkedHashSet)
    public static void preserveInsertionOrder() throws InvalidCapacityException {
        System.out.println("=== UC5: Unique Ordered Formation (LinkedHashSet) ===");
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        System.out.println("Ordered Formation: " + trainFormation);
        System.out.println("------------------------------------\n");
    }

    // UC6: Key-Value Mapping (HashMap)
    public static void mapBogietoCapacity() throws InvalidCapacityException{
        System.out.println("=== UC6: Bogie Capacity Mapping (HashMap) ===");
        bogieCapacities.put("Sleeper", 72);
        bogieCapacities.put("AC Chair", 56);
        bogieCapacities.put("First Class", 24);

        for (Map.Entry<String, Integer> entry : bogieCapacities.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " seats");
        }
        System.out.println("------------------------------------\n");
    }

    // UC7: Custom Sorting (Comparator)
    public static void sortBogiesbyCapacity() throws InvalidCapacityException {
        System.out.println("=== UC7: Sort Bogies by Capacity (Comparator) ===");
        List<Bogie> list = new ArrayList<>();
        list.add(new Bogie("Sleeper", 72));
        list.add(new Bogie("First Class", 24));
        list.add(new Bogie("AC Chair", 56));

        System.out.println("Before Sorting: " + list);

        // Sorting logic
        list.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("After Sorting (Low to High): " + list);
        System.out.println("------------------------------------\n");
    }

    // UC8: Filtering (Streams)
    public static void filterPassengerBogies() throws InvalidCapacityException{
        System.out.println("=== UC8: Filter Passenger Bogies (Streams) ===");
        List<Bogie> allBogies = new ArrayList<>();
        allBogies.add(new Bogie("Sleeper", 72));
        allBogies.add(new Bogie("AC Chair", 56));
        allBogies.add(new Bogie("General", 90));

        System.out.println("Original List: " + allBogies);
        int threshold = 60;
        List<Bogie> highCapacity = allBogies.stream()
                .filter(b -> b.capacity > threshold)
                .collect(Collectors.toList());

        System.out.println("Bogies with > " + threshold + " seats: " + highCapacity);
        System.out.println("Original list size check: " + allBogies.size());
        System.out.println("------------------------------------\n");
    }
    // UC9: Group Bogies by Type (Collectors.groupingBy)
    public static void groupBogiesByType() throws InvalidCapacityException {
        System.out.println("=== UC9: Group Bogies by Type (Collectors.groupingBy) ===");

        List<Bogie> allBogies = new ArrayList<>();
        allBogies.add(new Bogie("Sleeper", 72));
        allBogies.add(new Bogie("AC Chair", 56));
        allBogies.add(new Bogie("Sleeper", 72));    // Second Sleeper
        allBogies.add(new Bogie("First Class", 24));
        allBogies.add(new Bogie("AC Chair", 56));   // Second AC Chair

        System.out.println("Original Flat List: " + allBogies);
        Map<String, List<Bogie>> groupedBogies = allBogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        System.out.println("\n--- Structured Train Consist Report ---");
        groupedBogies.forEach((type, list) -> {
            System.out.println("Type: [" + type + "] | Count: " + list.size());
            for (Bogie b : list) {
                System.out.println("   -> " + b);
            }
        });
        System.out.println("\nVerification: Total unique categories found: " + groupedBogies.size());
        System.out.println("Verification: Original list still has " + allBogies.size() + " bogies.");
        System.out.println("------------------------------------\n");
    }
    // UC10: Count Total Seats in Train (reduce)
    public static void countTotalSeats() throws InvalidCapacityException {
        System.out.println("=== UC10: Total Train Capacity (reduce) ===");
        List<Bogie> allBogies = new ArrayList<>();
        allBogies.add(new Bogie("Sleeper", 72));
        allBogies.add(new Bogie("AC Chair", 56));
        allBogies.add(new Bogie("First Class", 24));
        allBogies.add(new Bogie("General", 90));

        System.out.println("Calculating capacity for: " + allBogies);

        int totalSeats = allBogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);

        System.out.println("\n--- Operational Analytics ---");
        System.out.println("Total Passenger Bogies: " + allBogies.size());
        System.out.println("Total Train Seating Capacity: " + totalSeats + " seats");
        System.out.println("Verification: Original list integrity maintained (" + allBogies.size() + " units).");
        System.out.println("------------------------------------\n");
    }
    // UC11: Validate Train ID & Cargo Codes (Regex)
    public static void validateTrainData() throws InvalidCapacityException {
        System.out.println("=== UC11: Train Data Validation (Regex) ===");
        String trainIdRegex = "TRN-\\d{4}";
        String cargoCodeRegex = "PET-[A-Z]{2}";
        String[] testTrainIds = {"TRN-1234", "TRN12", "TRN-123", "TRN-ABCD"};
        String[] testCargoCodes = {"PET-AB", "PET-ab", "PET123", "GAS-XY"};
        Pattern trainPattern = Pattern.compile(trainIdRegex);
        Pattern cargoPattern = Pattern.compile(cargoCodeRegex);

        System.out.println("--- Validating Train IDs ---");
        for (String id : testTrainIds) {
            Matcher matcher = trainPattern.matcher(id);
            if (matcher.matches()) {
                System.out.println("✔ Valid: " + id);
            } else {
                System.out.println("❌ Invalid: " + id + " (Expected format: TRN-0000)");
            }
        }

        System.out.println("\n--- Validating Cargo Codes ---");
        for (String code : testCargoCodes) {
            Matcher matcher = cargoPattern.matcher(code);
            if (matcher.matches()) {
                System.out.println("Valid: " + code);
            } else {
                System.out.println("Invalid: " + code + " (Expected format: PET-XX)");
            }
        }
        System.out.println("------------------------------------\n");
    }
    // UC12: Safety Compliance Check for Goods Bogies (allMatch)
    public static void checkSafetyCompliance() throws InvalidCapacityException{
        System.out.println("=== UC12: Safety Compliance Check (allMatch) ===");

        List<Bogie> goodsConsist = new ArrayList<>();
        goodsConsist.add(new Bogie("Open", "Coal"));
        goodsConsist.add(new Bogie("Box", "Grain"));
        goodsConsist.add(new Bogie("Cylindrical", "Petroleum")); // Valid
        goodsConsist.add(new Bogie("Cylindrical", "Petroleum")); // Valid

        System.out.println("Inspecting Goods Consist: " + goodsConsist);

        boolean isSafe = goodsConsist.stream().allMatch(b -> {
            if (b.type.equals("Cylindrical")) {
                return b.cargo.equals("Petroleum");
            }
            return true;
        });

        System.out.println("\n--- Safety Inspection Report ---");
        if (isSafe) {
            System.out.println("STATUS: SECURE. All goods bogies comply with safety protocols.");
        } else {
            System.out.println("ALERT: UNSAFE! Cylindrical bogies detected with non-petroleum cargo.");
        }

        boolean emptySafe = new ArrayList<Bogie>().stream().allMatch(b -> false);
        System.out.println("Verification: Empty consist is safe by default: " + emptySafe);
        System.out.println("------------------------------------\n");
    }
    // UC13: Performance Comparison (Loops vs Streams)
    public static void comparePerformance() throws InvalidCapacityException {
        System.out.println("=== UC13: Performance Comparison (Loops vs Streams) ===");
        List<Bogie> largeConsist = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            largeConsist.add(new Bogie("Sleeper", 72));
            largeConsist.add(new Bogie("AC Chair", 56));
            largeConsist.add(new Bogie("First Class", 24));
        }

        int threshold = 60;
        long loopStart = System.nanoTime();
        List<Bogie> loopFiltered = new ArrayList<>();
        for (Bogie b : largeConsist) {
            if (b.capacity > threshold) {
                loopFiltered.add(b);
            }
        }
        long loopEnd = System.nanoTime();
        long loopDuration = loopEnd - loopStart;

        long streamStart = System.nanoTime();
        List<Bogie> streamFiltered = largeConsist.stream()
                .filter(b -> b.capacity > threshold)
                .collect(Collectors.toList());
        long streamEnd = System.nanoTime();
        long streamDuration = streamEnd - streamStart;

        System.out.println("--- Benchmark Results (1000+ Bogies) ---");
        System.out.println("Loop Result Count: " + loopFiltered.size());
        System.out.println("Stream Result Count: " + streamFiltered.size());

        System.out.println("\nLoop Execution Time   : " + loopDuration + " ns");
        System.out.println("Stream Execution Time : " + streamDuration + " ns");

        if (loopDuration < streamDuration) {
            System.out.println("\nResult: Traditional Loop was faster by " + (streamDuration - loopDuration) + " ns");
        } else {
            System.out.println("\nResult: Stream API was faster by " + (loopDuration - streamDuration) + " ns");
        }
        System.out.println("------------------------------------\n");
    }
    // UC14: Handle Invalid Bogie Capacity (Custom Exception)
    public static void handleInvalidCapacity()  {
        System.out.println("=== UC14: Custom Exception Handling (Fail-Fast) ===");

        try {
            System.out.println("Attempting to create valid bogie: Sleeper (72 seats)...");
            Bogie validBogie = new Bogie("Sleeper", 72);
            System.out.println("Successfully created: " + validBogie);

            System.out.println("\nAttempting to create invalid bogie: AC Chair (-10 seats)...");

            Bogie invalidBogie = new Bogie("AC Chair", -10);
            System.out.println("This should not be printed.");

        } catch (InvalidCapacityException e) {
            System.err.println("VALIDATION ERROR: " + e.getMessage());
        }

        try {
            System.out.println("\nAttempting to create invalid bogie: First Class (0 seats)...");
            Bogie zeroBogie = new Bogie("First Class", 0);
        } catch (InvalidCapacityException e) {
            System.err.println("VALIDATION ERROR: " + e.getMessage());
        }

        System.out.println("\nSystem Status: Handled all validation errors safely. Continuing...");
        System.out.println("------------------------------------\n");
    }
}