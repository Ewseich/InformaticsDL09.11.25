import java.util.*;
public class task111540 {
    static boolean[] used;
    static int n;
    static ArrayList<Integer>[] graph;
    static ArrayList<ArrayList<Integer>> comp;
    static ArrayList<Integer> compo;
    public static void dfs(int s){
        Stack<Integer> stack = new Stack<>();
        stack.push(s);
        used[s] = true;

        while (!stack.isEmpty()) {
            int v = stack.pop();
            compo.add(v+1);
            for (int i : graph[v]) {
                if (!used[i]) {
                    used[i] = true;
                    stack.push(i);
                }
            }
        }
        comp.add(compo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();
        int m = sc.nextInt();
        used = new boolean[n];
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt()-1;
            int b = sc.nextInt()-1;
            graph[a].add(b);
            graph[b].add(a);
        }
        comp = new ArrayList<>();
        int k = 0;
        for (int i = 0; i < n; i++) {
            if (!used[i]) {
                compo = new ArrayList<>();
                dfs(i);
                k++;
            }
        }
        System.out.println(k);
        for(ArrayList<Integer> i : comp) {
            System.out.println(i.size());
            Collections.sort(i);
            for(int j : i) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

    }
}
