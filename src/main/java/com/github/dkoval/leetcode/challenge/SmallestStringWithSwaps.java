package com.github.dkoval.leetcode.challenge;

import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * <a href="https://leetcode.com/problems/smallest-string-with-swaps/">Smallest String With Swaps</a>
 * <p>
 * You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.
 * <p>
 * You can swap the characters at any pair of indices in the given pairs any number of times.
 * <p>
 * Return the lexicographically smallest string that s can be changed to after using the swaps.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= s.length <= 10^5</li>
 *  <li>0 <= pairs.length <= 10^5</li>
 *  <li>0 <= pairs[i][0], pairs[i][1] < s.length</li>
 *  <li>s only contains lower case English letters</li>
 * </ul>
 */
public interface SmallestStringWithSwaps {

    String smallestStringWithSwaps(String s, List<List<Integer>> pairs);

    class SmallestStringWithSwapsRev1 implements SmallestStringWithSwaps {

        private static class UnionFind {
            // parent[i] is the parent of i
            final int[] parent;

            UnionFind(int n) {
                parent = new int[n];
                // initially, i is the parent to itself
                for (var i = 0; i < n; i++) {
                    parent[i] = i;
                }
            }

            int find(int x) {
                if (parent[x] != x) {
                    parent[x] = find(parent[x]);
                }
                return parent[x];
            }

            void union(int a, int b) {
                int px = find(a);
                int py = find(b);
                parent[px] = py;
            }
        }

        public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
            final var n = s.length();

            // connected components of pairs
            UnionFind uf = new UnionFind(n);
            for (var pair : pairs) {
                uf.union(pair.get(0), pair.get(1));
            }

            // connected components grouped by their root;
            // MIN heap maintains lexicographical order of characters belonging to the same component
            final var components = new HashMap<Integer, Queue<Character>>();
            for (var i = 0; i < n; i++) {
                final var root = uf.find(i);
                components.computeIfAbsent(root, _ -> new PriorityQueue<>()).add(s.charAt(i));
            }

            final var sb = new StringBuilder();
            for (var i = 0; i < n; i++) {
                final var root = uf.find(i);
                final var c = components.get(root).poll();
                sb.append(c);
            }
            return sb.toString();
        }
    }
}
