package graph;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

/**
 * Tests for instance methods of Graph.
 */
public abstract class GraphInstanceTest {

    // Testing strategy
    //   add(vertex):    new vertex, duplicate vertex
    //   set(s, t, w):   new edge, update existing edge, w = 0 removes edge,
    //                   w = 0 on missing edge, missing vertices are created,
    //                   self loop
    //   remove(vertex): vertex present / absent, vertex with in/out edges
    //   vertices():     empty graph, graph with vertices, result unmodifiable
    //   sources(t):     no sources, one source, several sources
    //   targets(s):     no targets, one target, several targets

    /**
     * Overridden by implementation-specific test classes.
     *
     * @return a new empty graph of the particular implementation being tested
     */
    public abstract Graph<String> emptyInstance();

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }

    @Test
    public void testInitialVerticesEmpty() {
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }

    @Test
    public void testAddNewVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertEquals(Set.of("A"), g.vertices());
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse(g.add("A"));
        assertEquals(1, g.vertices().size());
    }

    @Test
    public void testSetNewEdge() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "B", 5));
        assertEquals(Set.of("A", "B"), g.vertices());
        assertEquals(Map.of("B", 5), g.targets("A"));
        assertEquals(Map.of("A", 5), g.sources("B"));
    }

    @Test
    public void testSetUpdateEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 9));
        assertEquals(Map.of("B", 9), g.targets("A"));
    }

    @Test
    public void testSetZeroRemovesEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 0));
        assertTrue(g.targets("A").isEmpty());
        assertEquals(Set.of("A", "B"), g.vertices());
    }

    @Test
    public void testSetZeroMissingEdge() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "B", 0));
        assertTrue(g.vertices().isEmpty());
    }

    @Test
    public void testSetSelfLoop() {
        Graph<String> g = emptyInstance();
        g.set("A", "A", 3);
        assertEquals(Map.of("A", 3), g.targets("A"));
        assertEquals(Map.of("A", 3), g.sources("A"));
    }

    @Test
    public void testRemoveVertexWithEdges() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 1);
        g.set("B", "C", 2);
        g.set("C", "A", 3);
        assertTrue(g.remove("B"));
        assertEquals(Set.of("A", "C"), g.vertices());
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("C").isEmpty());
        assertEquals(Map.of("A", 3), g.targets("C"));
    }

    @Test
    public void testRemoveMissingVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse(g.remove("Z"));
        assertEquals(Set.of("A"), g.vertices());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testVerticesUnmodifiable() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.vertices().add("B");
    }

    @Test
    public void testSourcesMultiple() {
        Graph<String> g = emptyInstance();
        g.set("A", "C", 1);
        g.set("B", "C", 2);
        g.add("D");
        assertEquals(Map.of("A", 1, "B", 2), g.sources("C"));
        assertTrue(g.sources("D").isEmpty());
    }

    @Test
    public void testTargetsMultiple() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 1);
        g.set("A", "C", 2);
        assertEquals(Map.of("B", 1, "C", 2), g.targets("A"));
        assertTrue(g.targets("B").isEmpty());
    }
}
