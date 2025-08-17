# US026 – Complexity Analysis of US013 and US014

## User Story  

> As a **Product Owner**, I want to conclude about the efficiency of the algorithms developed in US13 and US14 by analysing their worstcase time complexity.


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

### US013 - Pseudocode

#### Main Method - Verify if Train can travel to Stations

    procedure verifyIfTrainCanTravelToStations(chosenStationTypes: List<StationTypeEnum> , isEletric: boolean)
        adjacencyMatrix := this.getAdjancencyMatrix(isEletric: boolean)
        transitiveClosure := adjacencyMatrix.calculateTransitiveClosure();
        trasitiveClosure := transitiveClosure.getMatrix()
        result := true
        chosenStationIndexes := getIndexesOfChosenStations(chosenStationTypes)
        for i:= 1 to v - 1 and result
            for j:= i + 1 to v - 1 and result
                if transitiveClosureMatrix[chosenStationIndexes.get(i)][chosenStationIndexes.get(j)] == 0 then
                    result := false
        return result

#### Method 1 - Get Adjacency Matrix

    procedure getAdjancencyMatrix(isEletric: boolean)
        resultMatrix = new Integer[stations.size][stations.size]
        for lineIndex := 1 to m  
            line := lines.get(lineIndex)
            if !isEletric or line.isElectrified()
                for i:= 1 to k
                    if stations.get(i).getName().equals(line.getFromStation().getName()))
                        for j := 1 to k
                            if stations.get(j).getName().equals(line.getToStation().getName())
                                resultMatrix[i][j] := 1
                                resulMatrix[i][j] := 1
        return resultMatrix : Matrix

#### Method 2 - Calculate Transitive Closure

    procedure calculateTransitiveClosure()
        if getMatrix().length == getMatrix()[0].length then
            powerMatricesList := Matrix[getMatrix.length]
            powerMatricesList[0] := this
            nextMatrix := this
            for i := 1 to n - 1
                powerMatricesList[i] = nextMatrix.boolMultiplyByMatrix(this)
                nextMatrix := powerMatricesList[i]
            return Matrix.boolSumAllMatrices(powerMatricesList)
        else
            return null

#### Method 3 - Bool Multiply By Matrix 

    procedure boolMultiplyByMatrix(other: Matrix)
        thisMatrix := this.getMatrix()
        otherMatrix := other.getMatrix()
        if thisMatrix[0].length == otherMatrix.length then
            resultMatrix := Integer[thisMatrix.length][otherMatrix[0].length]
            for i := 1 to n
                for j := 1 to n
                    resultMatrix[i][j] := 0
                    for k := 1 to n and resultMatrix[i][j] == 0
                        if thisMatrix[i][k] == 1 and otherMatrix[k][j] == 1 then
                            resultMatrix := 1
            return resultMatrix : Matrix
        else
            return null

#### Method 4 - Bool Sum Matrix

    procedure boolSumByMatrix(other Matrix)
        thisMatrix := this.getMatrix()
        otherMatrix := other.getMatrix()
        if thisMatrix.length == otherMatrix.length and thisMatrix[0].length == otherMatrix[0].length then 
            resultMatrix := Integer[thisMatrix.length][thisMatrix[0].length]
            for i := 1 to n 
                for j := 1 to n
                    resultMatrix[i][j] := (thisMatrix[i][j] := 1 or otherMatrix[i][j] := 1) ? 1 : 0
            return resultMatrix : Matrix
        else
            return null

#### Method 5 - Get Matrix

    procedure getMatrix()
        return matrix 

#### Method 6 - Get Indexes of Chosen Stations

    procedure getIndexesOfChosenStations(chosenStationTypes: List<StationTypeEnum>)
        indexes := new ArrayList<>
        for i := 1 to m 
            for j := 1 to v
                stationType := chosenStationTypes.get(j)
                if stationType == this.stations.get(i).getType()
                    indexes.add(i)
        return indexes

#### Legend of the Methods

    Matrix - class created for representing Matrices, an bidimensional array
    isEletric - parameter created to see if the railway line is electric or not
    List<StationTypeEnum> - list created with the Station Types inserted

#### Variables used
    n - size of the matrix
    m - number of stations
    k - number of lines 
    v - number of chosen stations

### Complexity Analysis

#### Main Method - Verify if Train can travel to Stations

| Lines        | Algorithm                |
|--------------|--------------------------|
| 1            | n³A    **See Table**     |
| 2            | n⁴A    **See Table**     |
| 3            | n⁴A    **See Table**     |
| 4            | 1A                       |
| 5            | n²A    **See Table**     |
| 6            | vAouI + 2vC              |
| 7            | (v²/2)AouI + v²C         |
| 8            | (v²/2)C                  |
| 9            | (v²/2)A                  |
| 10           | 1R                       |
| Total        | 2n⁴ + n³ + 3n² + 3n + 2  |
| O Estimation | O(n⁴)                    |
    
#### Method 1 - Get Adjacency Matrix

| Lines        | Algorithm                |
|--------------|--------------------------|
| 1            | 1A                       |
| 2            | (m+1)AouI + (m+1)C       |
| 3            | mA                       |
| 4            | 2mC                      |
| 5            | m(k+1)AouI + m(k+1)C     |
| 6            | mkC                      |
| 7            | mk(k+1)AouI + mk(k + 1)C |
| 8            | mk²C                     |
| 9            | mk²A                     |
| 10           | mk²A                     |
| 11           | 1R                       |
| Total        | 3mk² + 5mk + 7m + 4      |
| O Estimation | O(n³)                    |

#### Method 2 - Calculate Transitive Closure

| Lines        | Algorithm                             |
|--------------|---------------------------------------|
| 1            | 1C                                    |
| 2            | nA                                    |
| 3            | 1A                                    |
| 4            | 1A                                    |
| 5            | nAouI + nC                            |
| 6            | (n - 1)(n³A) + (n - 1)A **See Table** |
| 7            | (n - 1)A                              |
| 8            | 1R                                    |
| 9            | --                                    |
| 10           | 0                                     |
| Total        | n⁴ - n³ + 5n + 3                      |
| O Estimation | O(n⁴)                                 |

#### Method 3 - Bool Multiply By Matrix

| Lines        | Algorithm                      |
|--------------|--------------------------------|
| 1            | 1A                             |
| 2            | 1A                             |
| 3            | 1C                             |
| 4            | 1A                             |
| 5            | (n + 1)AouI + (n + 1)C         |
| 6            | n(n + 1)AouI + n(n + 1)C + nOp |
| 7            | n²A                            |
| 8            | n²(n + 1)AouI + n²(n + 1)C     |
| 9            | n³2C                           |
| 10           | n³A                            |
| 11           | 1R                             |
| 12           | 0                              |
| 13           | 0                              |
| Total        | 5n³ + 5n² + 5n + 7             |
| O Estimation | O(n³)                          |
 
#### Method 4 - Bool Sum Matrix

| Lines        | Algorithm                      |
|--------------|--------------------------------|
| 1            | 1A                             |
| 2            | 1A                             |
| 3            | 2C + 4Op                       |
| 4            | 1A + 2Op                       |
| 5            | (n + 1)AouI + (n + 1)C + 1Op   |
| 6            | n(n + 1)AouI + n(n + 1)C + nOp |
| 7            | n²(A + 2C + 4Op)               |
| 8            | 1R                             |
| 9            | 0                              |
| 10           | 0R                             |
| Total        | 9n² + 6n + 20                  |
| O Estimation | O(n²)                          |

#### Method 5 - Get Matrix

|  Lines       | Algorithm |
|--------------|-----------|
| 1            | 1R        |
| Total        | 1         |
| O Estimation | O(1)      |

#### Method 6 - Get Indexes of Chosen Stations

| Lines        | Algorithm                |
|--------------|--------------------------|
| 1            | 1A                       |
| 2            | (m + 1)AouI + (m + 1)C   |
| 3            | m(v + 1)AouI + m(v + 1)C |
| 4            | m*vA                     |
| 5            | m*vC                     |
| 6            | m*vA                     |
| 7            | 1R                       |
| Total        | 4mv + 4m + 4             |
| O Estimation | O(mv) or O(n²)           |


### Conclusion

After analysing all the tables developed, we get to the conclusion that the algorithm implemented on US014 has a temporal complexity of O(n⁴).

### US014 - Pseudocode

#### Main Code - Find Eulerian Path
    
    procedure findEulerianPath(matrix[1][1], matrix[2][2],..., matrix[n][n]: integers, preferredStart: integer)
        startIndex := getStartVertex(matrix, preferredStart)
        if startIndex == -1 then 
            return new Integer[0]
        edgeCount := 0
        for i := 1 to n 
            for j:= i + 1 to n - 1
                if matrix[i-1][j] > 0 then 
                    edgeCount := edgeCount + 1
        maxPathSize := edgeCount + 1
        matrixCopy := Integer[n][n]
        for i := 1 to n 
            for j:= 1 to n
                matrixCopy[i-1][j-1] := matrix[i-1][i-1]
        path := Integer[maxPathSize]
        pathSize := 0
        currrent[currentPathSize++] := 0
        while currentPathSize > 0
            current := currentPath[currentPathSize - 1]
            hasNeigbor := false
            for i := 1 to n
                if matrixCopy[current][i] > 0 then 
                   matrixCopy[current][i] := matrixCopy[current][i] - 1
                   matrixCopy[i][current] := matrixCopy[i][current] - 1
                    if currentPathSize < currentPath.length then 
                        currentPath[currentPathSize++] := i
                        hasNeighbor := true
                        break
            if not hasNeighbor and pathSize < maxPathSize then
                path[pathSize++] := current
                currentPathSize := currentPathSize - 1
        finalPath := Integer[pathSize]
        for i:= 1 to pathSize
            finalPath[i] := path[pathSize - 2 - i]
        return finalPath

#### Method 1 - Get Start Vertex
    
    procedure getStartVertex(matrix[1][1], matrix[2][2],..., matrix[n][n]: integers, preferredStart: integer)
        if matrix == null or matrix.length == 0 then 
            return -1
        oddVertices := Integer[matrix.length]
        oddCount := 0
        for  i := 1 to n 
            deg := degree(matrix, i);
            if deg % 2 != 0  then
                oddVertices[oddCount++] = i;
        if oddCount == 0 then
            if degree(matrix, preferredStart) > 0 then
                return preferredStart
            for i := 1 to n
                if degree(matrix, i) > 0 then
                    return i
        elseIf oddCount == 2
            for i :=1 to 2 
                if oddVertices[i-1] == preferredStart then 
                    return preferredStart
            return oddVertices[0]
        return - 1

#### Method 2 - Degree

    procedure degree(adjacencyMatrix[1][1], adjacencyMatrix[2][2],..., adjacencyMatrix[n][n]: integers, vertex: integer)
        degree := 0
        for i := 1 to n 
            if adjacencyMatrix[vertex][i-1] > 0 then 
                degree := degree + 1
        return degree

#### Method Legend 
    n - number of vertices in the graph

### Complexity Table

#### Main Method - Find Eulerian Path

| Lines          | Number of Times the Line is Executed       |
|----------------|--------------------------------------------|
| 1              | (10n² + 22n + 15)A + 1A                    |
| 2              | 1C                                         |
| 3              | 1R                                         |
| 4              | 1A                                         |
| 5              | (n + 1)AouI + (n + 1)C                     |
| 6              | (n(n-1)/2 + n)AouI + (n(n-1)/2 + n)C       |
| 7              | (n(n-1)/2)C                                |
| 8              | (n(n-1)/2)A + (n(n-1)/2)Op                 |
| 9              | 1A + 1Op                                   |
| 10             | 1A                                         |
| 11             | (n + 1)AouI + (n + 1)C                     |
| 12             | n²AouI + (n² + n)C                         |
| 13             | n²A                                        |
| 14             | 1A                                         |
| 15             | 1A                                         |
| 16             | 1A + 1I                                    |
| 17             | (n²/2 + n + 1)C                            |
| 18             | (n²/2 + n)A + (n²/2 + n)Op                 |
| 19             | (n²/2 + n)A                                |
| 20             | (n²/2 + n)(n + 1)AouI + (n²/2 + n)(n + 1)C |
| 21             | (n²/2 + n)nC                               |
| 22             | n²A + n²Op                                 |
| 23             | n²A + n²Op                                 |
| 24             | (n²/2)C                                    |
| 25             | (n²/2)A + (n²/2)I                          |
| 26             | (n²/2)A                                    |
| 27             | (n²/2)Op                                   |
| 28             | (n² + 2n)C                                 |
| 29             | 2nA + nI                                   |
| 30             | 2nA + nOp                                  |
| 31             | 1A                                         |
| 32             | (n²/2 + 1)AouI + (n²/2 + 1)C               |
| 33             | (n²/2)A + (n²/2)Op                         |
| 34             | 1R                                         |
| Total          | n³ + 10.5n² + 35n + 29                     |
| O Estimation   | O(n³)                                      |

#### Method 2 - Get Start Vertex 

| Lines          | Number of Times the Line is Executed |
|----------------|--------------------------------------|
| 1              | 2C                                   |
| 2              | 0R                                   |
| 3              | 1A                                   |
| 4              | 1A                                   |
| 5              | (n+1)AouI + (n+1)C                   |
| 6              | n(5n + 4)A   **See degree table**    |
| 7              | nOp + nOC                            |
| 8              | nA + nI                              |
| 9              | 1C                                   |
| 10             | 5n + 4 + 1C  **See degree table**    |
| 11             | 0R                                   |
| 12             | (n+1)AouI + (n+1)C                   |
| 13             | n(5n + 4) + nC  **See degree table** |
| 14             | 0R                                   |
| 15             | 0                                    |
| 16             | 0                                    | 
| 17             | 0                                    |
| 18             | 0                                    |
| 19             | 0                                    |
| 20             | 1R                                   |
| Total          | 10n² + 22n + 15                      |
| O Estimation   | O(n²)                                |

#### Method 2 - Degree

| Lines          | Number of Times the Line is Executed |
|----------------|--------------------------------------|
| 1              | 1A                                   |
| 2              | (n+1)AouI + (n+1)C                   |
| 3              | nC                                   |
| 4              | nA + nOp                             |
| 5              | 1R                                   |
| Total          | 5n + 4                               |
| O Estimation   | O(n)                                 |

### Conclusion

After analysing all the tables developed, we get to the conclusion that the algorithm implemented on US014 has a temporal complexity of O(n³).
