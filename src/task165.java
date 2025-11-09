import java.util.*;
public class task165 {
    static ArrayList<Integer>[] graph;
    static int[] color;
    static boolean Possible;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        color = new  int[n];
        int m = sc.nextInt();
        for  (int i = 0; i < m; i++) {
            int a = sc.nextInt()-1;
            int b = sc.nextInt()-1;
            graph[a].add(b);
            graph[b].add(a);
        }

        Possible = false;

        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                color[i] = 1;
                dfs(i);
            }
        }

        if (Possible) {
            System.out.println("NO");
        } else {
            System.out.println("YES");
            StringBuilder firstTable = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (color[i] == 1) {
                    firstTable.append(i+1).append(" ");
                }
            }
            System.out.println(firstTable.toString().trim());
        }

    }
    public static void dfs(int v) {
        if (Possible) return;

        for (int i : graph[v]) {
            if (color[i] == 0) {
                color[i] = 3 - color[v];
                dfs(i);
            } else if (color[i] == color[v]) {
                System.out.println("NO");
                System.exit(0);
            }
        }
    }
}
