package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * An implementation of Graph using a list of vertices, where each vertex
 * stores its own outgoing edges.
 */
public class ConcreteVerticesGraph implements Graph<String> {

    private final List<Vertex> vertices = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices) = a weighted directed graph whose vertices are the labels
    //   of the Vertex objects in vertices, and which has an edge v -> t with
    //   weight w for every vertex v whose targets map contains t -> w
    // Representation invariant:
    //   vertices is non-null and contains no null and no duplicate labels
    //   every target stored in a vertex is the label of a vertex in the list
    //   every stored weight is > 0
    // Safety from rep exposure:
    //   the field is private and final, Vertex objects are never returned
    //   vertices(), sources() and targets() return new collections

    public ConcreteVerticesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null;
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) {
            assert v != null;
            assert labels.add(v.getLabel());
        }
        for (Vertex v : vertices) {
            for (Map.Entry<String, Integer> e : v.getTargets().entrySet()) {
                assert labels.contains(e.getKey());
                assert e.getValue() > 0;
            }
        }
    }

    private Vertex find(String label) {
        for (Vertex v : vertices) {
            if (v.getLabel().equals(label)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public boolean add(String vertex) {
        if (find(vertex) != null) {
            return false;
        }
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }

    @Override
    public int set(String source, String target, int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("weight must be nonnegative");
        }
        if (weight > 0) {
            add(source);
            add(target);
        }
        Vertex src = find(source);
        if (src == null) {
            return 0;
        }
        int previous = src.setTarget(target, weight);
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String vertex) {
        Vertex v = find(vertex);
        if (v == null) {
            return false;
        }
        vertices.remove(v);
        for (Vertex other : vertices) {
            other.setTarget(vertex, 0);
        }
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        Set<String> result = new HashSet<>();
        for (Vertex v : vertices) {
            result.add(v.getLabel());
        }
        return Collections.unmodifiableSet(result);
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            Integer w = v.getTargets().get(target);
            if (w != null) {
                result.put(v.getLabel(), w);
            }
        }
        return result;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Vertex v = find(source);
        return v == null ? new HashMap<>() : v.getTargets();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Vertex v : vertices) {
            sb.append(v).append("\n");
        }
        return sb.toString().trim();
    }
}

/**
 * A mutable vertex that stores its label and its outgoing weighted edges.
 */
class Vertex {

    private final String label;
    private final Map<String, Integer> targets = new HashMap<>();

    // Abstraction function:
    //   AF(label, targets) = a vertex named label with an outgoing edge to
    //   every key t in targets, having weight targets.get(t)
    // Representation invariant:
    //   label is non-null, targets has no null keys and every value is > 0
    // Safety from rep exposure:
    //   fields are private and final, getTargets() returns a copy

    public Vertex(String label) {
        if (label == null) {
            throw new IllegalArgumentException("label must not be null");
        }
        this.label = label;
        checkRep();
    }

    private void checkRep() {
        assert label != null;
        for (Map.Entry<String, Integer> e : targets.entrySet()) {
            assert e.getKey() != null && e.getValue() > 0;
        }
    }

    public String getLabel() {
        return label;
    }

    public Map<String, Integer> getTargets() {
        return new HashMap<>(targets);
    }

    /**
     * Add, update or remove (weight = 0) the edge from this vertex to target.
     *
     * @return the previous weight, or 0 if there was no such edge
     */
    public int setTarget(String target, int weight) {
        Integer previous = weight == 0 ? targets.remove(target) : targets.put(target, weight);
        checkRep();
        return previous == null ? 0 : previous;
    }

    @Override
    public String toString() {
        return label + " -> " + targets;
    }
}
