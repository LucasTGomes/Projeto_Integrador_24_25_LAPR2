# US010 - Assign a Train to a Route

## 3. Design

### 3.1. Rationale

| Interaction ID | Question: Which class is responsible for... | Answer                     | Justification (with patterns)                                                                                 |
|:---------------|:--------------------------------------------|:---------------------------|:--------------------------------------------------------------------------------------------------------------|
| Step 1:        | ... interacting with the actor?             | AssignTrainRouteUI         | Pure Fabrication: there is no reason to assign this responsibility to any existing class in the Domain Model. |
|                | ... coordinating the US?                    | AssignTrainRouteController | Controller: Coordinates the logic between UI and domain classes                                               |
|                | ... knowing the current simulator?          | SimulatorController        | IE: knows the application data regarding the player.                                                          |
| Step 2:        | ... retrieving the list of trains?	         | Simulator                  | IE: has this data stored from US11, which is required to have been executed before US10.                      |
|                | ... converting domain trains to DTOs?       | TrainMapper                | Pure Fabrication: Handles conversion logic between model and DTO.                                             |
|                | ... keeping selected station?	              | AssignTrainRouteUI         | IE: stores user input                                                                                         |
| Step 3:        | ... getting cargo modes?	                   | AssignTrainRouteController | Controller: Coordinates data retrieval.                                                                       |
|                | ... providing cargo mode types?             | CargoModeEnum              | IE: responsible for providing its values.                                                                     |
| Step 4:        | ... creating route from selected stations?  | Simulator                  | Creator and IE: Owns station and routing logic.                                                               |
|                | ... getting existing or best route?         | Simulator                  | IE: Knows all defined routes and computes best paths.                                                         |
|                | ... creating a route DTO?                   | RouteDTO                   | Pure Fabrication: Represents route for transfer.                                                              |
|                | ... saving the route?	                      | Simulator                  | IE and Creator: Keeps the defined routes.                                                                     |
|                | ... assigning the route to the train?       | Train                      | 	IE: Each train knows its own route.                                                                          |
|                | ... showing operation result?               | AssignTrainRouteUI         | 	Pure Fabrication: Responsible for displaying results to the player.                                          |

### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* Route
* Simulator
* Train 
* CargoModeEnum

Other software classes (i.e. Pure Fabrication) identified:

* AssignTrainRouteUI 
* AssignTrainRouteController 
* Simulator Controller 
* RouteMapper 
* StationMapper 
* AssignTrainRouteMapper e assim na 10


## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US010-SD-full.svg)

### Split Diagrams

The following diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses Interaction Occurrence (a.k.a. Interaction Use).

![Sequence Diagram - split](svg/US010-SD-split.svg)

**Get Stations Partial SD**

![Sequence Diagram - Partial - Get Stations](svg/US010-SD-partial-get-stations.svg)


**Assign Train to Route Partial SD**

![Sequence Diagram - Partial - Assign Train to Route](svg/US010-SD-partial-assign-train-to-route.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/US010-CD.svg)