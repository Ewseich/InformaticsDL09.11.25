//import java.util.*;
//import java.io.*;
//
//public class task_165 {
//    static int n, m;
//    static ArrayList<Integer>[] g;
//    static int[] cl;
//
//    static int invert(int c) {
//        return c == 1 ? 2 : 1;
//    }
//
//    static void dfs(int v, int c) {
//        cl[v] = c;
//        for (int i = 0; i < g[v].size(); i++) {
//            int to = g[v].get(i);
//            if (cl[to] == 0) {
//                dfs(to, invert(c));
//            } else if (cl[to] == c) {
//                System.out.println("NO");
//                System.exit(0);
//            }
//        }
//    }
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        n = sc.nextInt();
//        m = sc.nextInt();
//
//        g = new ArrayList[n];
//        for (int i = 0; i < n; i++) {
//            g[i] = new ArrayList<>();
//        }
//        cl = new int[n];
//
//        for (int i = 0; i < m; i++) {
//            int a = sc.nextInt();
//            int b = sc.nextInt();
//            g[a - 1].add(b - 1);
//            g[b - 1].add(a - 1);
//        }
//
//        for (int i = 0; i < n; i++) {
//            if (cl[i] == 0) {
//                dfs(i, 1);
//            }
//        }
//
//        System.out.println("YES");
//
//        StringBuilder firstTable = new StringBuilder();
//        for (int i = 0; i < n; i++) {
//            if (cl[i] == 1) {
//                firstTable.append(i + 1).append(" ");
//            }
//        }
//        System.out.println(firstTable.toString().trim());
//    }
//}