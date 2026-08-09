import java.util.*;

public class Main {

    static int bfs(ArrayList<ArrayList<Integer>> adj, int d) {
        int count = 0, level = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        boolean[] inserted = new boolean[adj.size()];

        deque.addLast(1);
        inserted[1] = true;

        while(!deque.isEmpty()) {
            if(level > d) break;

            int size = deque.size();
            count += size;

            for(int i = 0; i < size; i++) {
                int temp = deque.removeFirst();

                for(int ngb : adj.get(temp)) {
                    if(!inserted[ngb]) {
                        deque.addLast(ngb);
                        inserted[ngb] = true;
                    }
                }
            }

            level++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 1; i <= m; i++) {
            int src = sc.nextInt();
            int dst = sc.nextInt();

            adj.get(src).add(dst);
            adj.get(dst).add(src);
        }

        System.out.println(bfs(adj, d));
    }
}