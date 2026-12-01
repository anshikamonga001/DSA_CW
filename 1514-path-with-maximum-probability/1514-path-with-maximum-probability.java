class Solution {
    public double maxProbability(int n, int[][] edges,
                                 double[] succProb,
                                 int start_node, int end_node) {
        List<List<double[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];
            adj.get(u).add(new double[]{v, p});
            adj.get(v).add(new double[]{u, p});
        }
        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[1], a[1])
        );
        double[] prob = new double[n];
        prob[start_node] = 1.0;
        pq.offer(new double[]{start_node, 1.0});
        while (!pq.isEmpty()) {
            double[] curr = pq.poll();
            int node = (int) curr[0];
            double probability = curr[1];
            if (node == end_node) {
                return probability;
            }
            for (double[] neighbour : adj.get(node)) {
                int next = (int) neighbour[0];
                double edgeProb = neighbour[1];
                double newProb = probability * edgeProb;
                if (newProb > prob[next]) {
                    prob[next] = newProb;
                    pq.offer(new double[]{next, newProb});
                }
            }
        }
        return 0.0;
    }
}
