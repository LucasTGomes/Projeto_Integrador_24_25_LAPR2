# US013 – Verify Train Route Compatibility

## User Story

> As a *Player*, given a railway with stations and railway lines, I want to verify whether a specific train (steam, diesel or electric) can travel between all chosen stations in the network, so that I know if full connectivity exists under my fuel‐type and station‐type constraints.


---


## Acceptance Criteria

- **AC01:**  The player should be able to choose the type of train (steam,
  diesel or electric) and station type (depot, station or terminal) in real
  time.
- **AC02:** A visualization of the stations, and the lines connecting stations
  of this scenario (using, for example, Graphviz or GraphStream pack
  ages) should be displayed to the player, where electrified railway lines
  are drawn with a different color from the others.
- **AC03:** All implemented procedures (except the used for graphic visual
  ization) must use primitive operations only, and not existing functions
  in JAVA libraries.
- **AC04:** The algorithm(s) implemented to solve this problem should
  be documented/detailed in the repository documentation (using mark
  down format).


---


## Solution Description

### Algorithm Overview

<br />In this user story, given a railway with stations and railway lines, the goal is to
verify if a specific train(steam, diesel or electric) can travel between two stations
belonging to the rail network. The player first selects a fuel type
(For electric trains, only electrified lines are considered) and one or more
station types.The system then builds a boolean adjacency matrix (A) of size N x N
(N represents the number of stations) reflecting only the allowed connections. It computes
the transitive closure of (A) by summing (boolean-OR) all powers 
(A^1, A^2, ..., A^N), where each (A^k) is obtained by boolean-multiplying
(A^{k-1}) by (A). The resulting matrix (T) marks reachability between every pair
of stations. Finally, the system checks each pair of chosen stations in (T): if all
are reachable, it reports success; otherwise a message should be displayed, 
informing the player that the connection is not possible .


---


### Conditions for Full Connectivity

- The adjacency matrix must reflect valid connections based on the train type:
  (Electric trains: Only electrified lines are included)
  (Steam/diesel trains: All lines are included).
- A path exists between two stations i and j if the transitive closure entry S[i][j]=1.
- Start and end stations must be of the player’s selected types.
  


### Strategy

#### Build Adjacency Matrix

The system invokes Simulator.getAdjancencyMatrix(isElectric) to produce an N×N boolean matrix A.
It initializes all entries to 0, then iterates through each RailwayLine in the network.If the player
has chosen a non-electric fuel, every line is considered; if “Electricity” is selected, only lines
with isElectrified() == true are included. For each valid line between stations i and j, the method
sets both A[i][j] and A[j][i] to 1, thereby capturing the undirected connectivity of the filtered
network.



#### Compute Transitive Closure

Once A is built, the system computes its transitive closure to determine reachability across any
number of hops. It uses Matrix.calculateTransitiveClosure(), which first stores A^1 = A. Then for
each k from 2 to  N, it calculates (A^k = A^(k-1) ⊗ A) using boolean‐matrix multiplication—where
an entry (i,j) becomes 1 if there exists at least one intermediate station m such that both
(A ^(k−1) )[ i ][ m ] = 1 and A[ m ][ j ] = 1 . After computing all powers up to A^N , it performs
an element‐wise boolean OR across them to produce the final closure matrix T.


#### Verify Connectivity

Finally, the system retrieves the list of station indices matching the player’s chosen station types
via Simulator.getIndexesOfChosenStations(...). It then examines each unordered pair (i,j) from this
list and checks the corresponding entry in 𝑇. If every inspected entry is 1, the system concludes
that the train can indeed travel between all selected stations and reports success; if any entry is
0,  a message should be displayed, informing the player that the connection is not possible.