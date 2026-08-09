import java.util.*;

public class Main {

    static void dfs(int node, int parent, int xorr, int k, int[] count,
                    int[] keys, ArrayList<ArrayList<Integer>> adj) {

        if(xorr >= k) count[0]++;

        for(int ngb : adj.get(node)) {
            if(ngb != parent) {
                dfs(ngb, node, xorr ^ keys[ngb], k, count, keys, adj);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int k = sc.nextInt();

        int[] count = {0};
        int[] keys = new int[N + 1];

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= N; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 1; i <= N; i++) {
            keys[i] = sc.nextInt();
        }

        for(int i = 1; i <= N - 1; i++) {
            int src = sc.nextInt();
            int dst = sc.nextInt();

            adj.get(src).add(dst);
            adj.get(dst).add(src);
        }

        dfs(1, -1, 0, k, count, keys, adj);

        System.out.println(count[0]);
    }
}