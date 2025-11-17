/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

/**
 * Tests for instance methods of Graph.
 * 
 * <p>PS2 instructions: you MUST NOT add constructors, fields, or non-@Test
 * methods to this class, or change the spec of {@link #emptyInstance()}.
 * Your tests MUST only obtain Graph instances by calling emptyInstance().
 * Your tests MUST NOT refer to specific concrete implementations.
 */
public abstract class GraphInstanceTest {
    
    // Testing strategy
    //   TODO
    
    /**
     * Overridden by implementation-specific test classes.
     * 
     * @return a new empty graph of the particular implementation being tested
     */
    public abstract Graph<String> emptyInstance();
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    @Test
    public void testInitialVerticesEmpty() {
        // TODO you may use, change, or remove this test
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }
    
	// 1. Creating new graph
    @Test
    public void testNewGraphIsEmpty() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.vertices().size());
    }
    
    // 2. Adding vertices
    @Test
    public void testAddVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertTrue(g.vertices().contains("A"));
    }

    // 3. Preventing duplicates
    @Test
    public void testAddDuplicateVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("X"));
        assertFalse(g.add("X"));
        assertEquals(1, g.vertices().size());
    }

    // 4. Removing vertices
    @Test
    public void testRemoveExistingVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.remove("A"));
        assertFalse(g.vertices().contains("A"));
    }

    @Test
    public void testRemoveNonexistentVertex() {
        Graph<String> g = emptyInstance();
        assertFalse(g.remove("Z"));
    }

    // 5a. Adding edges
    @Test
    public void testAddEdge() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        int prev = g.set("A", "B", 5);
        assertEquals(0, prev);
        assertEquals(Integer.valueOf(5), g.targets("A").get("B"));
    }

    // 5b. Updating edges
    @Test
    public void testUpdateEdge() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        g.set("A", "B", 5);
        int prev = g.set("A", "B", 9);
        assertEquals(5, prev);
        assertEquals(Integer.valueOf(9), g.targets("A").get("B"));
    }

    // 5c. Deleting edges by setting weight to 0
    @Test
    public void testDeleteEdge() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        g.set("A", "B", 5);
        int prev = g.set("A", "B", 0);
        assertEquals(5, prev);
        assertFalse(g.targets("A").containsKey("B"));
    }

    // 6. Checking vertex list
    @Test
    public void testVerticesList() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        g.add("C");
        Set<String> expected = new HashSet<>(Arrays.asList("A","B","C"));
        assertEquals(expected, g.vertices());
    }

    // 7. Checking source edges
    @Test
    public void testSources() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        g.add("C");
        g.set("A","C",7);
        g.set("B","C",4);
        Map<String,Integer> src = g.sources("C");
        assertEquals(Integer.valueOf(7), src.get("A"));
        assertEquals(Integer.valueOf(4), src.get("B"));
        assertEquals(2, src.size());
    }

    // 7. Checking target edges
    @Test
    public void testTargets() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        g.add("C");
        g.set("A","B",3);
        g.set("A","C",6);
        Map<String,Integer> tgt = g.targets("A");
        assertEquals(Integer.valueOf(3), tgt.get("B"));
        assertEquals(Integer.valueOf(6), tgt.get("C"));
        assertEquals(2, tgt.size());
    }
}
