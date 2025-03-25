import java.util.*;

/**
 * Student Graph
 */
class StudentGraph {
    private Map<UniversityStudent, List<Edge>> graph;

    /**
     * This constructor creates the new Hashmap and adds all the students to it.
     * @param students List of university students
     */
    public StudentGraph(List<UniversityStudent> students) {
        graph = new HashMap<>();
        for (UniversityStudent student : students) {
            graph.put(student, new ArrayList<>());
        }
    }

    /**
     * This method adds a edge between two students by adding the edge consisting of Student2 and the wight for Student 1 and vice versa for Student 2
     * @param student1 UniversityStudent 1
     * @param student2 UniversityStudent 2
     * @param weight weight
     */
    public void addEdge(UniversityStudent student1, UniversityStudent student2, int weight){
        graph.get(student1).add(new Edge(student2, weight));
        graph.get(student2).add(new Edge(student1, weight));
    }

    /**
     * This method obtains all of the neighbouring edges of a specific student.
     * @param student UniversityStudent
     * @return all neighbouring edges
     */
    public List<Edge> getNeighbours(UniversityStudent student){
        return graph.getOrDefault(student, new ArrayList<>());

    }

    /**
     * This returns all the students in the graph
     * @return all nodes
     */
    public Set<UniversityStudent> getAllNodes() {
        return graph.keySet();
    }

    /**
     * This displays the graph for debugging purposes.
     */
    public void displayGraph() {
        for (UniversityStudent student : graph.keySet()) {
            System.out.print(student.getName() + " -> ");
            for (Edge edge : graph.get(student)) {
                System.out.print("(" + edge.student.getName() + ", " + edge.weight + ") ");
            }
            System.out.println();
        }
    }

    /**
     * This class defines an edge to be consisting of a student and weight.
     */
    static class Edge {
        UniversityStudent student;
        int weight;
    Edge(UniversityStudent student, int weight) {
        this.student = student;
        this.weight = weight;
    }
    public String getName(){
        return student.getName();
    }
}
}
