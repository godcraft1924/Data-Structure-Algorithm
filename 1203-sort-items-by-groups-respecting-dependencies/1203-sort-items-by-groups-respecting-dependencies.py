from collections import deque

class Solution:
    def sortItems(self, n: int, m: int, group: list[int], beforeItems: list[list[int]]) -> list[int]:
        # 1. Assign unique group IDs to ungrouped items (-1)
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        # 2. Build graphs and in-degree arrays for both items and groups
        item_graph = [[] for _ in range(n)]
        item_indegree = [0] * n
        
        group_graph = [set() for _ in range(m)]
        group_indegree = [0] * m

        for curr in range(n):
            for prev in beforeItems[curr]:
                item_graph[prev].append(curr)
                item_indegree[curr] += 1
                
                if group[prev] != group[curr]:
                    if group[curr] not in group_graph[group[prev]]:
                        group_graph[group[prev]].add(group[curr])
                        group_indegree[group[curr]] += 1

        # Helper for Kahn's Algorithm
        def topo_sort(graph, indegree, total_nodes):
            queue = deque([i for i in range(total_nodes) if indegree[i] == 0])
            order = []
            while queue:
                node = queue.popleft()
                order.append(node)
                for neighbor in graph[node]:
                    indegree[neighbor] -= 1
                    if indegree[neighbor] == 0:
                        queue.append(neighbor)
            return order if len(order) == total_nodes else []

        # 3. Topologically sort groups and items independently
        sorted_groups = topo_sort(group_graph, group_indegree, m)
        sorted_items = topo_sort(item_graph, item_indegree, n)

        if not sorted_groups or not sorted_items:
            return []

        # 4. Bucket sorted items by group and assemble final order
        grouped_items = [[] for _ in range(m)]
        for item in sorted_items:
            grouped_items[group[item]].append(item)

        result = []
        for grp in sorted_groups:
            result.extend(grouped_items[grp])

        return result
