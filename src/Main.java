import java.io.IOException;
import java.util.*;

/**
 * This is the main testing class
 */
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide the input file name as a command-line argument.");
            return;
        }
        String inputFile = args[0];
        try {
            List<UniversityStudent> students = DataParser.parseStudents(inputFile);

            // Roommate matching
            GaleShapley.assignRoommates(students);

            // Pod formation
            //StudentGraph graph = new StudentGraph(students);
            UniversityStudent alice = new UniversityStudent(
                    "Alice", 20, "Female", 3, "Computer Science", 3.8,
                    Arrays.asList("Quiet", "Non-Smoker"), Arrays.asList("Google", "Amazon")
            );
            UniversityStudent bob = new UniversityStudent(
                    "Bob", 21, "Male", 4, "Electrical Engineering", 3.6,
                    Arrays.asList("Night Owl"), Arrays.asList("Tesla", "SpaceX")
            );
            UniversityStudent charlie = new UniversityStudent(
                    "Charlie", 22, "Male", 2, "Mathematics", 3.9,
                    Arrays.asList("Early Bird", "Gym Enthusiast"), Arrays.asList("NASA", "IBM")
            );

            // Create graph with students
            StudentGraph graph = new StudentGraph(Arrays.asList(alice, bob, charlie));

            // Add edges with weights (representing connection strength)
            graph.addEdge(alice, bob, 5);
            graph.addEdge(alice, charlie, 5);
            graph.addEdge(bob, charlie, 5);
            System.out.println("All Nodes in Graph:");
            for (UniversityStudent student : graph.getAllNodes()) {
                System.out.println(student.getName());
            }

            // Test getNeighbors for Alice
            System.out.println("\nNeighbors of Alice:");
            for (StudentGraph.Edge edge : graph.getNeighbours(alice)) {
                System.out.println(edge.getName());
            }

            // Display the adjacency list
            graph.displayGraph();

            PodFormation podFormation = new PodFormation(graph);
            podFormation.formPods(4);

            // Referral path finding
            ReferralPathFinder pathFinder = new ReferralPathFinder(graph);
            // TODO: Implement user interaction for specifying a target company

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
