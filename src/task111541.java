import java.util.*;
public class task111541 {
    static Scanner sc;
    static int n;
    static boolean[] used;
    static int[][] graph;
    public static void dfs (int v) {
        used[v] = true;
        for (int i = 0; i < n; i++) {
            if (graph[v][i] == 1 && !used[i])
                dfs(i);
        }
    }

    public static void main(String[] args) {
        sc = new Scanner(System.in);
        n = sc.nextInt();
        used = new boolean[n];
        graph = new int[n][n];
//        System.out.println(Arrays.toString(used));
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                graph[i][j] = sc.nextInt();
        int count = 0;
        for (int i = 0; i < n; i++)
            for (int j = i; j < n; j++) {
                if (graph[i][j] == 1) count++;
            }

        dfs(0);
//        System.out.println(Arrays.toString(used));
        for (int i = 0; i < n; i++)
            if (!used[i]) {
                System.out.println("NO");
                return;
            }
        if (count == n-1) System.out.println("YES");
        else System.out.println("NO");

    }
}