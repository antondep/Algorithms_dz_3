import java.util.*;
public class MinEdgeCover {
    public static void main(String[] args) {

        System.out.println("Example 1: Simple Bipartite Graph");

        int V1 = 6;
        Graph g1 = new Graph(V1);

        g1.addEdge(0, 3);
        g1.addEdge(0, 4);
        g1.addEdge(1, 3);
        g1.addEdge(1, 4);
        g1.addEdge(2, 4);
        g1.addEdge(2, 5);

        processGraph(g1, V1);

        System.out.println("\n" + "\n");

        System.out.println("Example 2: Graph with Odd Cycle");

        int V2 = 5;
        Graph g2 = new Graph(V2);
        g2.addEdge(0, 1);
        g2.addEdge(1, 2);
        g2.addEdge(2, 3);
        g2.addEdge(3, 4);
        g2.addEdge(4, 0);

        processGraph(g2, V2);

        System.out.println("\n"  + "\n");

        System.out.println("Example 3: Graph with Isolated Vertex");

        int V3 = 4;
        Graph g3 = new Graph(V3);
        g3.addEdge(0, 1);

        processGraph(g3, V3);
    }

    private static void processGraph(Graph g, int V) {

        if (g.hasIsolatedVertices()) {
            return;
        }

        long startTime = System.nanoTime();
        List<int[]> M_max = g.findMaxMatching();
        long endTime = System.nanoTime();

        System.out.print("M_max: {");
        for (int i = 0; i < M_max.size(); i++) {
            System.out.print("(" + M_max.get(i)[0] + ", " + M_max.get(i)[1] + ")" + (i < M_max.size() - 1 ? ", " : ""));
        }
        System.out.println("}");

        List<int[]> C_min = g.findMinEdgeCover(M_max);

        System.out.println("(|C_min|): " + C_min.size());
        System.out.print("C_min: {");
        for (int i = 0; i < C_min.size(); i++) {
            System.out.print("(" + C_min.get(i)[0] + ", " + C_min.get(i)[1] + ")" + (i < C_min.size() - 1 ? ", " : ""));
        }
        System.out.println("}");

        boolean formulaCheck = C_min.size() == (V - M_max.size());
        System.out.println("V - |M_max| = " + (V - M_max.size())
                + (formulaCheck ? " Matches" : " Does not match"));

        System.out.printf("Time: %.0f\n", (double) (endTime - startTime));
    }
}