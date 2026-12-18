package graph;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Map;

import org.junit.Test;

/**
 * Tests for ConcreteVerticesGraph and Vertex.
 */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {

    // Testing strategy for ConcreteVerticesGraph.toString()
    //   empty graph, graph with edges
    // Testing strategy for Vertex
    //   constructor: valid label, null label
    //   setTarget: add, update, remove; getTargets returns a copy

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }

    @Test
    public void testToStringEmpty() {
        assertEquals("", emptyInstance().toString());
    }

    @Test
    public void testToStringWithEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 4);
        assertTrue(g.toString().contains("A -> {B=4}"));
    }

    @Test
    public void testVertexSetTarget() {
        Vertex v = new Vertex("A");
        assertEquals(0, v.setTarget("B", 2));
        assertEquals(2, v.setTarget("B", 5));
        assertEquals(Map.of("B", 5), v.getTargets());
        assertEquals(5, v.setTarget("B", 0));
        assertTrue(v.getTargets().isEmpty());
    }

    @Test
    public void testVertexGetTargetsIsCopy() {
        Vertex v = new Vertex("A");
        v.setTarget("B", 1);
        v.getTargets().put("C", 9);
        assertEquals(Map.of("B", 1), v.getTargets());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVertexNullLabel() {
        new Vertex(null);
    }
}
