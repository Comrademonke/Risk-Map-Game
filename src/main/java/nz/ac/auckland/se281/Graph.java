package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Graph<T> {
  private Map<T, Set<T>> adjacencyMap;

  public Graph() {
    this.adjacencyMap = new HashMap<>();
  }

  public void addVertex(T node) {
    adjacencyMap.putIfAbsent(node, new LinkedHashSet<>());
  }

  public void addEdge(T node1, T node2) {
    addVertex(node1);
    addVertex(node2);
    // Only need to connect it one way
    adjacencyMap.get(node1).add(node2);
  }

  public List<T> getFastestRoute(T start, T end) {
    //Initialize list for visited places and Queue for the visiting places
    List<T> visited = new ArrayList<>();
    Queue<T> queue = new LinkedList<>();
    Map<T, T> parentMap = new HashMap<>();
    parentMap.put(start, null);
    queue.add(start);
    visited.add(start);
    while (!queue.isEmpty()) {
      T node = queue.poll();
      //If the final destination is found
      if (node.equals(end)) {
        List<T> path = new ArrayList<>();
        for (T n = end; n != null; n = parentMap.get(n)) {
          path.add(n);
        }
        //traverses the reversed path to give the fastest route
        Collections.reverse(path);
        return path;
      }
      for (T n : adjacencyMap.get(node)) {
        if (!visited.contains(n)) {
          visited.add(n);
          queue.add(n);
          parentMap.put(n, node);
        }
      }
    }
    return new ArrayList<>();
  }
}
