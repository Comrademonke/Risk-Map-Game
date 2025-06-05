package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Graph<T> {
  private Map<T, List<T>> adjacencyMap;

  public Graph() {
    this.adjacencyMap = new HashMap<>();
  }

  public void addVertex(T node) {
    adjacencyMap.putIfAbsent(node, new LinkedList<>());
  }

  public void addEdge(T node1, T node2) {
    addVertex(node1);
    addVertex(node2);
    // Only need to connect it one way
    adjacencyMap.get(node1).add(node2);
  }

  public List<T> getPathBFS(T start, T end) {
    List<T> visited = new ArrayList<>();
    Queue<T> queue = new LinkedList<>();
    Map<T, T> parentMap = new HashMap<>();
    parentMap.put(start, null);
    queue.add(start);
    visited.add(start);
    while (!queue.isEmpty()) {
      T node = queue.poll();
      if (node.equals(end)) {
        List<T> path = new ArrayList<>();
        for (T n = end; n != null; n = parentMap.get(n)) {
          path.add(n);
        }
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
