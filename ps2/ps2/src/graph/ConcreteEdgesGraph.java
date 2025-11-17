/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import java.util.*;

/**
 * An implementation of Graph.
 * 
 * <p>PS2 instructions: you MUST use the provided rep.
 */



public class ConcreteEdgesGraph<L> implements Graph<L> {

    /*
     * Representation:
     * vertices: set of vertex labels.
     * edges: list of Edge<L> objects. Each represents source→target with weight.
     *
     * Rep invariant:
     *  - vertices != null
     *  - edges != null
     *  - every edge’s source and target are in vertices
     *  - no duplicate edges with same (source,target)
     *
     * Abstraction function:
     *  AF(this) = a directed weighted graph whose vertex set = vertices,
     *             and whose edges = set of all (e.source, e.target, e.weight) in edges.
     *
     * Rep exposure:
     *  - vertices returned as unmodifiable copy.
     *  - sources() and targets() return defensive copies.
     *  - Edge objects stored privately; list never exposed.
     */

    private final Set<L> vertices = new HashSet<>();
    private final List<Edge<L>> edges = new ArrayList<>();

    private void checkRep() {
        assert vertices != null;
        assert edges != null;
        for (Edge<L> e : edges) {
            assert vertices.contains(e.getSource());
            assert vertices.contains(e.getTarget());
        }
        Set<String> pairCheck = new HashSet<>();
        for (Edge<L> e : edges) {
            String k = e.getSource() + "->" + e.getTarget();
            assert !pairCheck.contains(k);
            pairCheck.add(k);
        }
    }

    @Override
    public boolean add(L vertex) {
        Objects.requireNonNull(vertex);
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public int set(L source, L target, int weight) {
        Objects.requireNonNull(source);
        Objects.requireNonNull(target);

        vertices.add(source);
        vertices.add(target);

        for (int i = 0; i < edges.size(); i++) {
            Edge<L> e = edges.get(i);
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                int old = e.getWeight();
                if (weight == 0) {
                    edges.remove(i);
                } else {
                    edges.set(i, new Edge<>(source, target, weight));
                }
                checkRep();
                return old;
            }
        }

        if (weight > 0) {
            edges.add(new Edge<>(source, target, weight));
        }

        checkRep();
        return 0;
    }

    @Override
    public boolean remove(L vertex) {
        Objects.requireNonNull(vertex);
        if (!vertices.contains(vertex)) return false;

        vertices.remove(vertex);

        edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex));

        checkRep();
        return true;
    }

    @Override
    public Set<L> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override
    public Map<L, Integer> sources(L target) {
        Map<L,Integer> out = new HashMap<>();
        for (Edge<L> e : edges) {
            if (e.getTarget().equals(target)) {
                out.put(e.getSource(), e.getWeight());
            }
        }
        return Collections.unmodifiableMap(out);
    }

    @Override
    public Map<L, Integer> targets(L source) {
        Map<L,Integer> out = new HashMap<>();
        for (Edge<L> e : edges) {
            if (e.getSource().equals(source)) {
                out.put(e.getTarget(), e.getWeight());
            }
        }
        return Collections.unmodifiableMap(out);
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        b.append("Vertices: ").append(vertices).append("\n");
        b.append("Edges:\n");
        for (Edge<L> e : edges) {
            b.append("  ").append(e.toString()).append("\n");
        }
        return b.toString();
    }
}


/**
 * TODO specification
 * Immutable.
 * This class is internal to the rep of ConcreteEdgesGraph.
 * 
 * <p>PS2 instructions: the specification and implementation of this class is
 * up to you.
 */


class Edge<L> {
	
	/*
	 * Representation:
	 *  immutable triple: source, target, weight.
	 *
	 * Rep invariant:
	 *  - source != null
	 *  - target != null
	 *  - weight >= 0
	 *
	 * Abstraction function:
	 *  AF(this) = directed edge from source to target with given weight.
	 *
	 * Rep exposure:
	 *  - all fields private and final.
	 *  - no mutators.
	 */
	
    private final L source;
    private final L target;
    private final int weight;

    private void checkRep() {
        assert source != null;
        assert target != null;
        assert weight >= 0;
    }

    public Edge(L source, L target, int weight) {
        if (source == null || target == null || weight < 0) {
            throw new IllegalArgumentException();
        }
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }

    public L getSource() {
        return source;
    }

    public L getTarget() {
        return target;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}

