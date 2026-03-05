public class Main {

    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 4);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);

        graph.printGraph();
        System.out.println("--------");

        graph.addVertex(5);
        graph.addEdge(2, 5);
        graph.printGraph();

        System.out.println("Contains edge 3 and 2: " + graph.hasEdge(3, 2));
        System.out.println("Contains edge 1 and 4: " + graph.hasEdge(1, 4));

        graph.removeVertex(1);
        graph.removeEdge(3, 4);
        graph.printGraph();
    }
}
