# US028 – Complexity Analysis of US027

## User Story  

> As a **Product Owner**, I want to conclude about the efficiency of the above procedure, by analysing the worst-case time complexity.


---


## Acceptance Criteria

- **AC01:** The analysis report of the worst-case time complexity of the algorithms should be documented/detailed in the repository documentation (using markdown format). All the algorithms should be presented in pseudocode, where the complexity analysis should be made.  
- **AC02:** The procedure for the graphic visualization should be excluded from this analysis.

---


## Solution Description

### Code Description

    A - Atribuition of values
    I - Increment
    C - Comparison
    Op - Operation
    R - Return

### Pseudocode

#### Main Method - Compute Shortest Path through Stop Stations

    procedure computeShortestPathThroughStops(graph[1][1], graph[2][2],..., graph[n][n]: doubles, simulator : Simulator, stopIndices[1], stopIndices[2], ..., stopIndices[n] : integers)
        maxPossibleSize := graph.length * stopIndices.length
        tempPath := Integer[maxPossibleSize]
        pathSize := 0 
        for i := 1 to n - 1
            source := stopIndices[i - 1]
            target := stopIndices[i]
            prev := Integer[graph.length]
            dist := dijkstra(graph, source, prev)
            if dist[target] == +∞ then
                return null
            segmentPath := getPath(prev, target)
            if i > 0 then
                startIndex := 1
            else 
                startIndex := 0
            for j := startIndex to m - 1
                if pathSize >= maxPossibleSize then
                    return null
                tempPath[pathSize++] := segmentPath[j]
        finalPath := Integer[pathSize]
        for i:= 1 to m - 1 
            finalPath[i - 1] := tempPath[i - 1]
        return finalpath

#### Method Legend
    n - represents the number of stop stations
    m - represents the size of the path

#### Method 1 - Dijkstra Algorithm

    procedure dijkstra(graph[1][1], graph[2][2],..., graph[n][n]: doubles,  source: integer, prev[1], prev[2], ..., prev[n]: integers) 
        n := graph.length
        dist := double[n]
        visited := boolean[n]
        for i := 1 to n 
            dist[i - 1] := +∞
        for i := 1 to n 
            prev[i - 1] := -1
        dist[source] := 0
        for count := 1 to n - 1 
            u := getMinDistanceNode(dist, visited)
            if u == -1 then
                break
            visited[u] := true
            for j := 1 to n 
                if not visited[j-1] and graph[u][j-1] ≠ +∞ and dist[u] + graph[u][j-1] < dist[j-1] then
                    dist[j-1] := dist[u] + graph[u][j-1]
                    prev[j-1] := u
        return dist

#### Method 2 - Get Path
    
    procedure getPath(prev[1], prev[2], ..., prev[n]: integers, target: integer)
        size := 0
        i:= target
        while i ≠ -1 
            size := size + 1
            i := prev[i]
        path := Integer[size]
        index := size - 1
        i := target
        while i ≠ -1 
            path[index] := i
            index := index - 1
            i := prev[i]
        return path

#### Method 3 - Get Minimal Distance Node

    procedure getMinDistanceNode(dist[1], dist[2], ..., dist[n]: doubles, visited[1], visited[2], ..., visited[n]: booleans)
        min := +∞
        minIndex := -1
        for i := 1 to n 
            if not visited[i-1] and dist[i-1] < min
                min := dist[i-1]
                minIndex := i-1
        return minIndex

#### Method Legend
    n - represents the number of nodes in the graph


#### Complexity Table - Main Method

| Lines        | Number of Times the Line is Executed |
|--------------|--------------------------------------|
| 1            | 1A                                   |
| 2            | 1A                                   |
| 3            | 1A                                   |
| 4            | nAouI + nC                           |
| 5            | (n-1)A                               |
| 6            | (n-1)A                               |
| 7            | (n-1)A                               |
| 8            | (n-1)(n²)A                           |
| 9            | (n-1)C                               |
| 10           | 0                                    |
| 11           | (n-1)(n²)A                           |
| 12           | (n-1)C                               |
| 13           | (n-1)A                               |
| 14           | --                                   |
| 15           | 1A                                   |
| 16           | (n-1)A + m(n-1)C + (m-1)(n-1)AouI    |
| 17           | m(n-1)C                              |
| 18           | 0                                    |
| 19           | (n-1)(m-1)A                          |
| 20           | 1A                                   |
| 21           | 1A + mC + (m-1)I                     |
| 22           | (m-1)A                               |
| 23           | 1R                                   |
| Total        | 14n³ + 10n + 3mn - 10 - 3m           |
| O Estimation | O(n³)                                |

procedure computeShortestPathThroughStops(graph[1][1], graph[2][2],..., graph[n][n]: doubles, simulator : Simulator, stopIndices[1], stopIndices[2], ..., stopIndices[n] : integers)
maxPossibleSize := graph.length * stopIndices.length
tempPath := Integer[maxPossibleSize]
pathSize := 0
for i := 1 to n - 1
source := stopIndices[i - 1]
target := stopIndices[i]
prev := Integer[graph.length]
dist := dijkstra(graph, source, prev)
if dist[target] == +∞ then
return null
segmentPath := getPath(prev, target)
if i > 0 then
startIndex := 1
else
startIndex := 0
for j := startIndex to m - 1
if pathSize >= maxPossibleSize then
return null
tempPath[pathSize++] := segmentPath[j]
finalPath := Integer[pathSize]
for i:= 1 to m - 1
finalPath[i - 1] := tempPath[i - 1]
return finalpath

#### Table Complexity - Method 1 - Dijkstra Algorithm

| Lines        | Number of Times the Line is Executed                       |
|--------------|------------------------------------------------------------|
| 1            | 1A                                                         |
| 2            | 1A                                                         |
| 3            | 1A                                                         |
| 4            | (n+1)AouI + (n+1)C                                         |
| 5            | nA + nOp                                                   |
| 6            | (n+1)AorI + (n+1)C                                         |
| 7            | nA + nOp                                                   |
| 8            | 1A + 1Op                                                   |
| 9            | nAouI + nC                                                 |
| 10           | (n - 1)(9n + 6)A   **See Get Minimal Distance Node Table** |
| 11           | (n-1)C                                                     |
| 12           | --                                                         |
| 13           | (n-1)A + (n - 1)Op                                         |
| 14           | (n - 1)(n + 1)AouI + (n - 1)(n + 1)C                       |
| 15           | (n - 1)n(9Op + 3C)                                         |
| 16           | (n - 1)n(A + 4Op)                                          |
| 17           | (n - 1)n(A + Op)                                           |
| 18           | 1R                                                         |
| Total        | 29n² - 5n - 1                                              |
| O Estimation | O(n²)                                                      |

#### Complexity Table - Method 2 - Get Path

| Lines        | Number of Times the Line is Executed |
|--------------|--------------------------------------|
| 1            | 1A                                   |
| 2            | 1A                                   |
| 3            | (n + 1)C                             |
| 4            | nA + nOp                             |
| 5            | nA + nOp                             |
| 6            | 1A                                   |
| 7            | 1A + 1Op                             |
| 8            | 1A                                   |
| 9            | (n + 1)C                             |
| 10           | nA                                   |
| 11           | nA + nOp                             |
| 12           | nA + nOp                             |
| 13           | 1R                                   |
| Total        | 11n + 9                              |
| O Estimation | O(n)                                 |

#### Complexity Table - Method 3 - Get Minimal Distance Node

| Lines        | Number of Times the Line is Executed |
|--------------|--------------------------------------|
| 1            | 1A                                   |
| 2            | 1A                                   |
| 3            | (n+1)AorI + (n+1)C                   |
| 4            | nC + 2nOp                            |
| 5            | nA + nOp                             |
| 6            | nA + nP                              |
| 7            | 1R                                   |
| Total        | 9n + 5                               |
| O Estimation | O(n)                                 | 

### Conclusion

After analysing all the tables developed, we get to the conclusion that the algorithm implemented on US027 has a temporal complexity of O(n^3).
