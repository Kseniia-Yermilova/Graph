import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph {
    private final Map<Integer, Set<Integer>> graph;

    public Graph() {

        this.graph = new HashMap<>();
    }

    public void addVertex(int vertex) {

        graph.putIfAbsent(vertex, new HashSet<>());
    }

    public void addEdge(int source, int destination) {

        if (!hasVertex(source)) {
            addVertex(source);
        }
        if (!hasVertex(destination)) {
            addVertex(destination);
        }
        graph.get(source).add(destination);
        graph.get(destination).add(source);
    }

    public void removeVertex(int vertex) {

        if (!hasVertex(vertex)) return;

        else {
            graph.remove(vertex);
            for (Integer v : graph.keySet()) {
                removeEdge(vertex, v);
            }
        }
    }

    public void removeEdge(int source, int destination) {

        if (hasVertex(source)) {
            graph.get(source).remove(destination);
        }
        if (hasVertex(destination)) {
            graph.get(destination).remove(source);
        }
    }

    public boolean hasVertex(int vertex) {
        return graph.containsKey(vertex);
    }

    public boolean hasEdge(int source, int destination) {
        if (!hasVertex(source)) return false;
        return graph.get(source).contains(destination);
    }

    public void printGraph() {

        for (Map.Entry<Integer, Set<Integer>> entry : graph.entrySet()) {
            int vertex = entry.getKey();
            Set<Integer> neighbors = entry.getValue();
            for (int neighbor : neighbors) {
                if (vertex < neighbor) {
                    System.out.println(vertex + " -- " + neighbor);
                }
            }
        }
    }
}
