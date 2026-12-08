class Solution:
    def validPath(self, n: int, edges: list[list[int]], source: int, destination: int) -> bool:
        
        seen = set()
        edge_map = defaultdict(list)
        for u, v in edges:
            edge_map[u].append(v)
            edge_map[v].append(u)

        def dfs(i):
            seen.add(i)
            if i == destination:
                return True
            
            for j in edge_map[i]:
                if j not in seen:
                    if dfs(j):
                        return True

            return False
            

        return dfs(source)


