package com.github.dkoval.leetcode.challenge;

import java.util.*;

/**
 * <a href="https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/">Sort Items by Groups Respecting Dependencies (Hard)</a>
 * <p>
 * There are n items each belonging to zero or one of m groups where group[i] is the group that the i-th item belongs to
 * and it's equal to -1 if the i-th item belongs to no group. The items and the groups are zero indexed.
 * A group can have no item belonging to it.
 * <p>
 * Return a sorted list of the items such that:
 * <ul>
 *  <li>The items that belong to the same group are next to each other in the sorted list.</li>
 *  <li>There are some relations between these items where beforeItems[i] is a list containing all the items that should come before the i-th item in the sorted array (to the left of the i-th item).</li>
 * </ul>
 * Return any solution if there is more than one solution and return an empty list if there is no solution.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= m <= n <= 3 * 104</li>
 *  <li>group.length == beforeItems.length == n</li>
 *  <li>-1 <= group[i] <= m - 1</li>
 *  <li>0 <= beforeItems[i].length <= n - 1</li>
 *  <li>0 <= beforeItems[i][j] <= n - 1</li>
 *  <li>i != beforeItems[i][j]</li>
 *  <li>beforeItems[i] does not contain duplicates elements.</li>
 * </ul>
 */
public interface SortItemsByGroupsRespectingDependencies {

    int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems);

    // Resource: https://www.youtube.com/watch?v=--ZX-B0_hBA
    class SortItemsByGroupsRespectingDependenciesRev1 implements SortItemsByGroupsRespectingDependencies {

        @Override
        public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
            // assign each item to a unique group
            for (var i = 0; i < n; i++) {
                if (group[i] == -1) {
                    group[i] = m++;
                }
            }

            // idea: topological sort on items and groups
            final var prerequisites = buildPrerequisites(n, m, group, beforeItems);

            final var sortedItems = topologicalSort(prerequisites.items);
            if (sortedItems.isEmpty()) {
                return new int[0];
            }

            final var sortedGroups = topologicalSort(prerequisites.groups);
            if (sortedGroups.isEmpty()) {
                return new int[0];
            }

            return prepareResult(sortedItems, sortedGroups, group);
        }

        private PrerequisitesHolder buildPrerequisites(int n, int m, int[] group, List<List<Integer>> beforeItems) {
            final var items = new Prerequisites(n);
            final var groups = new Prerequisites(m);

            for (var i = 0; i < n; i++) {
                for (var before : beforeItems.get(i)) {
                    items.dependencies.computeIfAbsent(before, _ -> new ArrayList<>()).add(i);
                    items.indegrees[i]++;

                    // dependencies between groups of items
                    if (group[before] != group[i]) {
                        groups.dependencies.computeIfAbsent(group[before], _ -> new ArrayList<>()).add(group[i]);
                        groups.indegrees[group[i]]++;
                    }
                }
            }
            return new PrerequisitesHolder(items, groups);
        }

        private List<Integer> topologicalSort(Prerequisites prerequisites) {
            final var n = prerequisites.indegrees.length;

            // BFS, start with items that have no dependencies
            final var q = new ArrayDeque<Integer>();
            for (var i = 0; i < n; i++) {
                if (prerequisites.indegrees[i] == 0) {
                    q.offer(i);
                }
            }

            final var res = new ArrayList<Integer>();
            while (!q.isEmpty()) {
                final var u = q.poll();
                res.add(u);

                for (var v : prerequisites.dependencies.getOrDefault(u, List.of())) {
                    prerequisites.indegrees[v]--;
                    if (prerequisites.indegrees[v] == 0) {
                        // all dependencies for neighbor got resolved
                        q.offer(v);
                    }
                }
            }

            // check if there's a cycle
            return (res.size() == n) ? res : List.of();
        }

        private int[] prepareResult(List<Integer> sortedItems, List<Integer> sortedGroups, int[] group) {
            final var n = sortedItems.size();

            // sorted items by group they belong to
            final var sortedItemsByGroup = new HashMap<Integer, List<Integer>>();
            for (var i : sortedItems) {
                sortedItemsByGroup.computeIfAbsent(group[i], _ -> new ArrayList<>()).add(i);
            }

            var index = 0;
            final var res = new int[n];
            for (var g : sortedGroups) {
                for (var item : sortedItemsByGroup.getOrDefault(g, List.of())) {
                    res[index++] = item;
                }
            }
            return res;
        }

        private static class Prerequisites {
            // dependencies[i] are the elements depending on i
            final Map<Integer, List<Integer>> dependencies = new HashMap<>();
            // indegree of the i-th element
            final int[] indegrees;

            Prerequisites(int n) {
                indegrees = new int[n];
            }
        }

        private record PrerequisitesHolder(
                Prerequisites items,
                Prerequisites groups
        ) {
        }
    }
}
