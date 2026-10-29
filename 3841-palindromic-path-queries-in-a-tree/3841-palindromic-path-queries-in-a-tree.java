
import java.util.*;

class Solution {
    private List<Integer>[] tree;
    private int[][] up;
    private int[] depth, tin, tout, baseMask, bit;
    private int timer, n, LOG;
    private char[] chars;

    public List<Boolean> palindromePath(
            int n, int[][] edges, String s, String[] queries) {

        this.n = n;
        chars = s.toCharArray();

        tree = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            tree[edge[0]].add(edge[1]);
            tree[edge[1]].add(edge[0]);
        }

        LOG = 1;
        while ((1 << LOG) <= n) {
            LOG++;
        }

        up = new int[LOG][n];
        depth = new int[n];
        tin = new int[n];
        tout = new int[n];
        baseMask = new int[n];
        bit = new int[n + 2];
        timer = 0;

        buildTree();

        List<Boolean> answer = new ArrayList<>();

        for (String query : queries) {
            StringTokenizer st = new StringTokenizer(query);
            String type = st.nextToken();
            int u = Integer.parseInt(st.nextToken());

            if (type.equals("update")) {
                char c = st.nextToken().charAt(0);

                if (chars[u] != c) {
                    int delta = mask(chars[u]) ^ mask(c);

                    // Update prefix XOR for every node in u's subtree.
                    rangeXor(tin[u], tout[u], delta);
                    chars[u] = c;
                }
            } else {
                int v = Integer.parseInt(st.nextToken());

                int l = lca(u, v);

                int prefixU = baseMask[u] ^ pointQuery(tin[u]);
                int prefixV = baseMask[v] ^ pointQuery(tin[v]);

                int pathMask =
                        prefixU ^ prefixV ^ mask(chars[l]);

                answer.add(Integer.bitCount(pathMask) <= 1);
            }
        }

        return answer;
    }

    // Iterative DFS: computes Euler intervals, root-prefix masks and ancestors.
    private void buildTree() {
        int[] stack = new int[2 * n + 5];
        boolean[] visited = new boolean[n];
        int top = 0;

        up[0][0] = 0;
        baseMask[0] = mask(chars[0]);
        visited[0] = true;
        stack[top++] = 0;

        while (top > 0) {
            int x = stack[--top];

            // Negative values represent exit events.
            if (x < 0) {
                tout[~x] = timer;
                continue;
            }

            int u = x;
            tin[u] = ++timer;

            // Exit only after all descendants have been processed.
            stack[top++] = ~u;

            for (int i = tree[u].size() - 1; i >= 0; i--) {
                int v = tree[u].get(i);

                if (visited[v]) {
                    continue;
                }

                visited[v] = true;
                up[0][v] = u;
                depth[v] = depth[u] + 1;
                baseMask[v] = baseMask[u] ^ mask(chars[v]);

                for (int k = 1; k < LOG; k++) {
                    up[k][v] = up[k - 1][up[k - 1][v]];
                }

                stack[top++] = v;
            }
        }
    }

    private int mask(char c) {
        return 1 << (c - 'a');
    }

    // Fenwick tree supporting XOR point updates.
    private void add(int idx, int value) {
        while (idx <= n) {
            bit[idx] ^= value;
            idx += idx & -idx;
        }
    }

    private int prefix(int idx) {
        int result = 0;

        while (idx > 0) {
            result ^= bit[idx];
            idx -= idx & -idx;
        }

        return result;
    }

    // XOR every Euler position in the inclusive range [left, right].
    private void rangeXor(int left, int right, int value) {
        add(left, value);
        add(right + 1, value);
    }

    private int pointQuery(int idx) {
        return prefix(idx);
    }

    private int lca(int u, int v) {
        if (depth[u] < depth[v]) {
            int temp = u;
            u = v;
            v = temp;
        }

        int difference = depth[u] - depth[v];

        for (int k = LOG - 1; k >= 0; k--) {
            if ((difference & (1 << k)) != 0) {
                u = up[k][u];
            }
        }

        if (u == v) {
            return u;
        }

        for (int k = LOG - 1; k >= 0; k--) {
            if (up[k][u] != up[k][v]) {
                u = up[k][u];
                v = up[k][v];
            }
        }

        return up[0][u];
    }
}
