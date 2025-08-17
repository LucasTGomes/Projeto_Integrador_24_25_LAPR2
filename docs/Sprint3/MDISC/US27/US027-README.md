# US027 - Find Shortest Route Between Stations and Railway Lines

## User Story  

> US27 - As a **Player**, given a scenario with stations and railway lines, I want to get one of the shortest routes between two stations, which goes through an ordered list of stations I choose.


---


## Acceptance Criteria

- **AC01:** A visualization of the scenario should be displayed to the player, where the shortest route is drawn with a different color. 
- **AC02:** All implemented procedures (except those used for graphic visualization) must only use primitive operations, and not existing functions in JAVA libraries.

---


## Solution Description

### Dijkstra Algorithm 

To solve this problem we used the Dijkstra Algorithm, this algorithm accepts as input a graph (in this case the weighted adjacency Matrix) non-oriented, connected with  positive edge weights, but it can be adapted for directed graphs and arbitrary edge costs, in this problem we used a non-oriented graph.

In our case the algorithm receives an adjacency matrix (`graph[i][j]` represents the edge weight, or infinity if no edge exists). The algorithm initializes a distance array (`dist[])` with infinity (except for the source node, set to 0), a visited array to track processed nodes, and a predecessor array (`prev[]`) to reconstruct paths. 

In each iteration, it selects the unvisited node with the smallest tentative distance (via `getMinDistanceNode()`), marks it as visited, and updates distances for its neighbors if a shorter path is found. 

After processing, the shortest path from the source to any target can be reconstructed using `getPath()` by backtracking through `prev[]`, while `calculatePathDistance()` sums edge weights along a given path. 


