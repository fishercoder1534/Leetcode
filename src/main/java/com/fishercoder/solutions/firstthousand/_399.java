package com.fishercoder.solutions.firstthousand;

import java.util.*;

public class _399 {

    public static class Solution1 {
        /*
         * Credit: https://medium.com/@null00/leetcode-evaluate-division-52a0158488c1
         */
        private Map<String, String> root;
        private Map<String, Double> rate;

        public double[] calcEquation(
                List<List<String>> equations, double[] values, List<List<String>> queries) {
            root = new HashMap<>();
            rate = new HashMap<>();
            int n = equations.size();
            for (int i = 0; i < n; ++i) {
                String X = equations.get(i).get(0);
                String Y = equations.get(i).get(1);
                root.put(X, X);
                root.put(Y, Y);
                rate.put(X, 1.0);
                rate.put(Y, 1.0);
            }

            for (int i = 0; i < n; ++i) {
                String X = equations.get(i).get(0);
                String Y = equations.get(i).get(1);
                union(X, Y, values[i]);
            }

            double[] result = new double[queries.size()];
            for (int i = 0; i < queries.size(); ++i) {
                String X = queries.get(i).get(0);
                String Y = queries.get(i).get(1);
                if (!root.containsKey(X) || !root.containsKey(Y)) {
                    result[i] = -1;
                    continue;
                }

                String rootx = findRoot(X, X, 1.0);
                String rooty = findRoot(Y, Y, 1.0);
                result[i] = rootx.equals(rooty) ? rate.get(X) / rate.get(Y) : -1.0;
            }

            return result;
        }

        private void union(String X, String Y, double v) {
            String rootx = findRoot(X, X, 1.0);
            String rooty = findRoot(Y, Y, 1.0);
            root.put(rootx, rooty);
            double r1 = rate.get(X);
            double r2 = rate.get(Y);
            rate.put(rootx, v * r2 / r1);
        }

        private String findRoot(String originalX, String X, double r) {
            if (root.get(X).equals(X)) {
                root.put(originalX, X);
                rate.put(originalX, r * rate.get(X));
                return X;
            }

            return findRoot(originalX, root.get(X), r * rate.get(X));
        }
    }

    public static class Solution2 {
        /**
         * I had the idea of using UnionFind, almost 10 years later....:)
         * Gemini helped me complete this algorithm.
         *
         */
        public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
            UnionFind uf = new UnionFind();

            // 1. Build the Union-Find structure from the given equations
            for (int i = 0; i < equations.size(); i++) {
                String numerator = equations.get(i).get(0);
                String denominator = equations.get(i).get(1);
                uf.union(numerator, denominator, values[i]);
            }

            // 2. Evaluate each query
            double[] ans = new double[queries.size()];
            for (int i = 0; i < queries.size(); i++) {
                String numerator = queries.get(i).get(0);
                String denominator = queries.get(i).get(1);
                ans[i] = uf.query(numerator, denominator);
            }

            return ans;
        }

        private static class UnionFind {
            // Maps variable -> parent variable
            private final Map<String, String> parent = new HashMap<>();
            // Maps variable -> ratio (variable / parent)
            private final Map<String, Double> weight = new HashMap<>();

            private void add(String x) {
                if (!parent.containsKey(x)) {
                    parent.put(x, x);
                    weight.put(x, 1.0);
                }
            }

            // Finds the root representative and compresses the path while updating weights
            public String find(String x) {
                String p = parent.get(x);
                if (!p.equals(x)) {
                    String root = find(p);
                    parent.put(x, root);
                    // x / root = (x / p) * (p / root)
                    weight.put(x, weight.get(x) * weight.get(p));
                }
                return parent.get(x);
            }

            // Merges sets given x / y = value
            public void union(String x, String y, double value) {
                add(x);
                add(y);

                String rootX = find(x);
                String rootY = find(y);

                if (!rootX.equals(rootY)) {
                    parent.put(rootX, rootY);
                    // rootX / rootY = (y / rootY) * (x / y) / (x / rootX)
                    weight.put(rootX, weight.get(y) * value / weight.get(x));
                }
            }

            // Returns x / y if connected, otherwise -1.0
            public double query(String x, String y) {
                if (!parent.containsKey(x) || !parent.containsKey(y)) {
                    return -1.0;
                }

                String rootX = find(x);
                String rootY = find(y);

                if (!rootX.equals(rootY)) {
                    return -1.0;
                }

                // (x / root) / (y / root) = x / y
                return weight.get(x) / weight.get(y);
            }
        }
    }

    public static class Solution3 {
        /**
         * DFS, authored by Gemini
         */
        public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
            // 1. Build adjacency list: node -> (neighbor -> weight)
            Map<String, Map<String, Double>> graph = new HashMap<>();
            for (int i = 0; i < equations.size(); i++) {
                String u = equations.get(i).get(0);
                String v = equations.get(i).get(1);
                double val = values[i];

                graph.computeIfAbsent(u, k -> new HashMap<>()).put(v, val);
                graph.computeIfAbsent(v, k -> new HashMap<>()).put(u, 1.0 / val);
            }

            // 2. Evaluate each query via DFS
            double[] ans = new double[queries.size()];
            for (int i = 0; i < queries.size(); i++) {
                String start = queries.get(i).get(0);
                String end = queries.get(i).get(1);
                ans[i] = dfs(start, end, 1.0, graph, new HashSet<>());
            }

            return ans;
        }

        private double dfs(String curr, String target, double accProduct,
                           Map<String, Map<String, Double>> graph, Set<String> visited) {
            if (!graph.containsKey(curr) || !graph.containsKey(target)) {
                return -1.0;
            }
            if (curr.equals(target)) {
                return accProduct;
            }

            visited.add(curr);
            for (Map.Entry<String, Double> neighbor : graph.get(curr).entrySet()) {
                String nextNode = neighbor.getKey();
                if (!visited.contains(nextNode)) {
                    double res = dfs(nextNode, target, accProduct * neighbor.getValue(), graph, visited);
                    if (res != -1.0) {
                        return res;
                    }
                }
            }

            return -1.0;
        }
    }

    public static class Solution4 {
        /**
         * BFS, authored by Gemini
         */
        private static class NodeWeight {
            String node;
            double weight;

            NodeWeight(String node, double weight) {
                this.node = node;
                this.weight = weight;
            }
        }

        public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
            Map<String, Map<String, Double>> graph = new HashMap<>();
            for (int i = 0; i < equations.size(); i++) {
                String u = equations.get(i).get(0);
                String v = equations.get(i).get(1);
                double val = values[i];

                graph.computeIfAbsent(u, k -> new HashMap<>()).put(v, val);
                graph.computeIfAbsent(v, k -> new HashMap<>()).put(u, 1.0 / val);
            }

            double[] ans = new double[queries.size()];
            for (int i = 0; i < queries.size(); i++) {
                ans[i] = bfs(queries.get(i).get(0), queries.get(i).get(1), graph);
            }

            return ans;
        }

        private double bfs(String start, String target, Map<String, Map<String, Double>> graph) {
            if (!graph.containsKey(start) || !graph.containsKey(target)) {
                return -1.0;
            }
            if (start.equals(target)) {
                return 1.0;
            }

            Queue<NodeWeight> queue = new ArrayDeque<>();
            Set<String> visited = new HashSet<>();

            queue.offer(new NodeWeight(start, 1.0));
            visited.add(start);

            while (!queue.isEmpty()) {
                NodeWeight curr = queue.poll();
                if (curr.node.equals(target)) {
                    return curr.weight;
                }

                for (Map.Entry<String, Double> neighbor : graph.get(curr.node).entrySet()) {
                    String nextNode = neighbor.getKey();
                    if (!visited.contains(nextNode)) {
                        visited.add(nextNode);
                        queue.offer(new NodeWeight(nextNode, curr.weight * neighbor.getValue()));
                    }
                }
            }

            return -1.0;
        }
    }


}
