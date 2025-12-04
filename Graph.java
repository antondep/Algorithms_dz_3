import java.util.*;

/**
 * Реалізація графа та алгоритму знаходження Максимального Паросполучення (МП)
 * для подальшого визначення Мінімального Реберного Покриття (МРП).
 * * УВАГА: Реалізований алгоритм пошуку МП (DFS-based) є коректним лише для 
 * дводольних графів. Для загальних графів потрібен складніший алгоритм Едмондса.
 * Однак, логіка побудови МРП на основі МП є правильною для будь-якого графа без ізольованих вершин.
 */
class Graph {
    private final int V; // Кількість вершин
    private final Map<Integer, List<Integer>> adj; // Список суміжності

    // Масив для збереження паросполучення: match[v] = u, якщо ребро (u,v) входить в M
    private int[] match; 
    // Масив для відстеження відвіданих вершин під час DFS
    private boolean[] visited; 

    public Graph(int V) {
        this.V = V;
        this.adj = new HashMap<>();
        for (int i = 0; i < V; i++) {
            adj.put(i, new ArrayList<>());
        }
    }

    /**
     * Додає ребро між вершинами u та v.
     */
    public void addEdge(int u, int v) {
        // Вершини нумеруються від 0 до V-1.
        if (u < 0 || u >= V || v < 0 || v >= V) {
            throw new IllegalArgumentException("Wrong number of vertex");
        }
        adj.get(u).add(v);
        adj.get(v).add(u); // Неорієнтований граф
    }

    /**
     * Крок 1: Перевірка наявності ізольованих вершин.
     * @return true, якщо є ізольовані вершини, інакше false.
     */
    public boolean hasIsolatedVertices() {
        for (int i = 0; i < V; i++) {
            if (adj.get(i).isEmpty()) {
                System.out.println(i + " has an isolation");
                return true;
            }
        }
        return false;
    }

    /**
     * Рекурсивний пошук у глибину для знаходження збільшуючого шляху.
     * @param u Поточна вершина
     * @return true, якщо знайдено збільшуючий шлях, інакше false.
     */
    private boolean dfsMatch(int u) {
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                visited[v] = true;
                // Якщо v не покрита (match[v] == -1) 
                // АБО можна знайти збільшуючий шлях від match[v]
                if (match[v] < 0 || dfsMatch(match[v])) {
                    match[v] = u; // Збільшення паросполучення
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Крок 2: Знаходження Максимального Паросполучення (МП).
     * @return Список ребер максимального паросполучення.
     */
    public List<int[]> findMaxMatching() {
        match = new int[V];
        Arrays.fill(match, -1);
        int matchingSize = 0;

        // Спрощений алгоритм: намагаємося знайти збільшуючий шлях для кожної вершини
        for (int u = 0; u < V; u++) {
            // Масив visited має скидатися для кожного пошуку збільшуючого шляху
            visited = new boolean[V];
            if (dfsMatch(u)) {
                matchingSize++;
            }
        }
        
        System.out.println("(|M_max|): " + matchingSize);

        // Перетворення масиву match на список ребер M_max
        List<int[]> M_max = new ArrayList<>();
        for (int v = 0; v < V; v++) {
            if (match[v] != -1 && match[v] < v) { // Додаємо ребро лише один раз
                M_max.add(new int[]{match[v], v});
            }
        }
        return M_max;
    }

    /**
     * Крок 3: Побудова Мінімального Реберного Покриття (МРП).
     * @param M_max Список ребер максимального паросполучення.
     * @return Список ребер мінімального реберного покриття.
     */
    public List<int[]> findMinEdgeCover(List<int[]> M_max) {
        if (hasIsolatedVertices()) {
            return Collections.emptyList();
        }

        Set<Integer> coveredVertices = new HashSet<>();
        List<int[]> C_min = new ArrayList<>(M_max);

        // 1. Позначити всі вершини, покриті M_max
        for (int[] edge : M_max) {
            coveredVertices.add(edge[0]);
            coveredVertices.add(edge[1]);
        }

        // 2. Для кожної непокритої вершини, додати довільне інцидентне ребро
        for (int u = 0; u < V; u++) {
            if (!coveredVertices.contains(u)) {
                // Вершина u є непокритою. Додати довільне ребро (u, v) з E.
                // Оскільки ми перевірили на ізольовані вершини, adj.get(u) не буде порожнім.
                int v = adj.get(u).get(0); 
                
                int[] newEdge = (u < v) ? new int[]{u, v} : new int[]{v, u};
                
                // Перевірка, щоб уникнути дублювання, хоча в ідеалі, 
                // додається лише одне ребро, яке вже не входить до M_max.
                // Оскільки ми вже додали M_max, тут додаються ребра з E \ M_max.
                boolean isDuplicate = false;
                for (int[] existingEdge : C_min) {
                    if ((existingEdge[0] == newEdge[0] && existingEdge[1] == newEdge[1])) {
                        isDuplicate = true;
                        break;
                    }
                }
                
                if (!isDuplicate) {
                    C_min.add(newEdge);
                }
                
                // Позначити вершини як покриті, щоб не обробляти їх знову (хоча для цього алгоритму 
                // має бути лише одна непокрита вершина на кожну пару в M_max, але тут 
                // ми робимо ітерацію по V, щоб гарантувати покриття).
                coveredVertices.add(u);
                coveredVertices.add(v);
            }
        }

        return C_min;
    }
}
