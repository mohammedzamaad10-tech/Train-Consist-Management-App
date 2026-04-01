import java.util.LinkedHashSet;

public class main {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create LinkedHashSet for train formation
        LinkedHashSet<String> train = new LinkedHashSet<>();

        // Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");

        // Add duplicate bogie
        train.add("Sleeper"); // duplicate (will be ignored)

        // Display final formation
        System.out.println("Train Formation: " + train);
    }
}