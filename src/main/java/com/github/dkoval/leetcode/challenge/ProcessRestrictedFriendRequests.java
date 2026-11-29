package com.github.dkoval.leetcode.challenge;

/**
 * <a href="https://leetcode.com/problems/process-restricted-friend-requests/">Process Restricted Friend Requests</a>
 * <p>
 * You are given an integer n indicating the number of people in a network. Each person is labeled from 0 to n - 1.
 * <p>
 * You are also given a 0-indexed 2D integer array restrictions, where restrictions[i] = [xi, yi] means that
 * person xi and person yi cannot become friends, either directly or indirectly through other people.
 * <p>
 * Initially, no one is friends with each other. You are given a list of friend requests as a 0-indexed 2D integer array requests,
 * where requests[j] = [uj, vj] is a friend request between person uj and person vj.
 * <p>
 * A friend request is successful if uj and vj can be friends. Each friend request is processed in the given order
 * (i.e., requests[j] occurs before requests[j + 1]), and upon a successful request, uj and vj become direct friends
 * for all future friend requests.
 * <p>
 * Return a boolean array result, where each result[j] is true if the jth friend request is successful or false if it is not.
 * <p>
 * Note: If uj and vj are already direct friends, the request is still successful.
 * <p>
 * Constraints:
 * <ul>
 *  <li>2 <= n <= 1000</li>
 *  <li>0 <= restrictions.length <= 1000</li>
 *  <li>restrictions[i].length == 2</li>
 *  <li>0 <= xi, yi <= n - 1</li>
 *  <li>xi != yi</li>
 *  <li>1 <= requests.length <= 1000</li>
 *  <li>requests[j].length == 2</li>
 *  <li>0 <= uj, vj <= n - 1</li>
 *  <li>uj != vj</li>
 * </ul>
 */
public interface ProcessRestrictedFriendRequests {

    boolean[] friendRequests(int n, int[][] restrictions, int[][] requests);

    class ProcessRestrictedFriendRequestsRev1 implements ProcessRestrictedFriendRequests {

        @Override
        public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
            final var uf = new UnionFind(n);

            final var result = new boolean[requests.length];
            for (var i = 0; i < requests.length; i++) {
                final var a = requests[i][0];
                final var b = requests[i][1];

                final var pa = uf.find(a);
                final var pb = uf.find(b);

                var ok = true;
                for (var restriction : restrictions) {
                    final var r1 = restriction[0];
                    final var r2 = restriction[1];

                    final var pr1 = uf.find(r1);
                    final var pr2 = uf.find(r2);

                    if ((pa == pr1 && pb == pr2) || (pa == pr2 && pb == pr1)) {
                        ok = false;
                        break;
                    }
                }

                result[i] = ok;
                if (ok) {
                    uf.union(a, b);
                }
            }
            return result;
        }

        static class UnionFind {
            private final int[] parent;

            UnionFind(int n) {
                parent = new int[n];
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

            boolean union(int a, int b) {
                int pa = find(a);
                int pb = find(b);
                if (pa != pb) {
                    parent[pa] = pb;
                    return true;
                }
                return false;
            }
        }
    }
}
