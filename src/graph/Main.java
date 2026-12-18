package graph;

/**
 * Small demo that builds the same graph with both implementations.
 */
public class Main {

    public static void main(String[] args) {
        Graph<String> edgesGraph = new ConcreteEdgesGraph();
        Graph<String> verticesGraph = new ConcreteVerticesGraph();

        for (Graph<String> g : java.util.List.of(edgesGraph, verticesGraph)) {
            System.out.println("=== " + g.getClass().getSimpleName() + " ===");
            g.add("A");
            g.set("A", "B", 5);
            g.set("B", "C", 3);
            g.set("C", "A", 2);
            System.out.println("Update A->B, previous weight: " + g.set("A", "B", 8));
            System.out.println("Vertices: " + g.vertices());
            System.out.println("Targets of A: " + g.targets("A"));
            System.out.println("Sources of A: " + g.sources("A"));
            System.out.println(g);
            System.out.println("Remove B: " + g.remove("B"));
            System.out.println("After removing B:");
            System.out.println(g);
            System.out.println();
        }
    }
}
