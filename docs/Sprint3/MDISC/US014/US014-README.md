# US014 – Find Maintenance Route

## User Story  

> As a *Player*, given a railway with stations and railway lines, I want to see a route that passes once, and only once, by each railway line to carry out maintenance on the lines.


---


## Acceptance Criteria

- **AC01:** The player should be able to choose between the maintenance of all lines, or only the electrified ones.
- **AC02:** A warning message should be displayed if such a route is not possible. If possible, the stations from which the route may start should be shown for the player to select.
- **AC03:** A visualization of the rail network (stations, railway lines) should be displayed to the player (e.g., using Graphviz or GraphStream), with electrified lines shown in a different color.
- **AC04:** All implemented procedures (except those used for graphical visualization) must use only primitive operations – no use of existing Java library functions.
- **AC05:** The algorithm(s) used must be documented in the project repository using Markdown.


---


## Solution Description

### Algorithm Overview

In this user story, given a railway with stations and railway lines, the goal is to create a route that allows the player
to go through each railway line exactly once. The player can choose whether they want to maintain all the lines or only the 
electrified ones. The system as the task to define if the route is available, and in that case, a list of stations where the
route can start must be presented to the player, so they can choose in which they want to begin. The system first builds 
adjacency matrices representing either the full railway network or only the electrified lines. Based on this, it verifies 
whether an Eulerian path or Eulerian circuit exists to determine route availability.
On the contrary, if the route isn't an eulerian path, a message
should be displayed, informing the player that the route is unavailable and suggest potential start points for partial traversal.


---


### Conditions for Eulerian Path

- The graph must be **connected**.
- For an **Eulerian Circuit**: all vertices must have **even degree**.
- For an **Eulerian Path**: exactly **two vertices** have **odd degree**.

### Strategy

- **Build Adjacency Matrices**

Given a railway with stations and railway lines, we built two adjacency matrices, through the method **"getAdjacencyMatrix"**
one including all the railway lines and another with only the electrified ones. These matrices represent the connectivity between stations,
where each cell indicates the number of railway lines (edges) between two stations (vertices).

- **Identify Vertices with Odd Degree**

In order to discover the Eulerian path, we first needed to identify the odd degree. If all the vertices are even, then we have an Eurelian Circuit (all the stations are potential starting points), and if exactly
two vertices have an odd degree, it's an Eurelian Path. 
To determine whether the vertices were Eulerian or not, we created the method **"getValidStartingPoints"**, where
given the staring station (vertex), by the player, and using the adjacency matrices, we are able to identify the degree
of the vertex. To calculate the degree of a vertex, we select the row of the matrix that corresponds to the vertex in question,
and sum all the values in that same row. The result of summing all the values in the row corresponding to a vertex gives the degree
of the vertex, which represents the total number of connections that the station has.

- **Find Eulerian Path or Circuit** 

To discover the Eulerian Path or Circuit, using the selected starting point, we made a copy of the graph’s adjacency matrix
to keep the original unaltered, using the method **"copyMatrix"**. The **"traversePath"** method explores all available connections 
from the current vertex. For each connection that hasn’t been used yet, it marks it as used and moves to the next connected vertex. 
This process continues until all connections from the current vertex have been visited. At the end,
the method returns the list of vertices showing the route covering all edges exactly once.