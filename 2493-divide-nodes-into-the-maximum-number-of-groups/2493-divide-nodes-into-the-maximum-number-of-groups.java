class Solution {
    public int magnificentSets(int n, int[][] edges) {
        List<Integer>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        int[] color = new int[n + 1];
        Arrays.fill(color, -1);

        List<List<Integer>> components = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (color[i] != -1) {
                continue;
            }

            List<Integer> component = new ArrayList<>();
            Queue<Integer> queue = new LinkedList<>();

            queue.offer(i);
            color[i] = 0;

            while (!queue.isEmpty()) {
                int node = queue.poll();
                component.add(node);

                for (int next : graph[node]) {
                    if (color[next] == -1) {
                        color[next] = 1 - color[node];
                        queue.offer(next);
                    } else if (color[next] == color[node]) {
                        return -1;
                    }
                }
            }

            components.add(component);
        }

        int ans = 0;

        for (List<Integer> component : components) {
            int maxGroups = 0;

            for (int start : component) {
                int[] dist = new int[n + 1];
                Arrays.fill(dist, -1);

                Queue<Integer> queue = new LinkedList<>();
                queue.offer(start);
                dist[start] = 0;

                int groups = 0;

                while (!queue.isEmpty()) {
                    int node = queue.poll();
                    groups = Math.max(groups, dist[node] + 1);

                    for (int next : graph[node]) {
                        if (dist[next] == -1) {
                            dist[next] = dist[node] + 1;
                            queue.offer(next);
                        }
                    }
                }

                maxGroups = Math.max(maxGroups, groups);
            }

            ans += maxGroups;
        }

        return ans;
    }
}