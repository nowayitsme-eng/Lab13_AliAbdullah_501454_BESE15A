package graph;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for ConcreteEdgesGraph and Edge.
 */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {

    // Testing strategy for ConcreteEdgesGraph.toString()
    //   empty graph, graph with edges
    // Testing strategy for Edge
    //   constructor: valid input, null source/target, negative weight
    //   getters and toString()

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }

    @Test
    public void testToStringEmpty() {
        assertEquals("Vertices: []\nEdges: []", emptyInstance().toString());
    }

    @Test
    public void testToStringWithEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 4);
        assertTrue(g.toString().contains("A -> B (4)"));
    }

    @Test
    public void testEdgeGetters() {
        Edge e = new Edge("A", "B", 7);
        assertEquals("A", e.getSource());
        assertEquals("B", e.getTarget());
        assertEquals(7, e.getWeight());
        assertEquals("A -> B (7)", e.toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullSource() {
        new Edge(null, "B", 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNegativeWeight() {
        new Edge("A", "B", -1);
    }
}
