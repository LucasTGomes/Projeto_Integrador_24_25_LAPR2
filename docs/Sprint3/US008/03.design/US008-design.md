# US008 - Add a Railway Line

## 3. Design

### 3.1. Rationale

| Interaction ID                                         | Question: Which class is responsible for...                           | Answer                   | Justification (with patterns)                                                                                     |
|:-------------------------------------------------------|:----------------------------------------------------------------------|:-------------------------|:------------------------------------------------------------------------------------------------------------------|
| Step 1: asks to build a railway line                   | ... interacting with the actor?                                       | AddRailwayLineUI         | Pure Fabrication: responsible for UI logic and user communication.                                               |
|                                                        | ... coordinating the User Story?                                      | AddRailwayLineController | Controller: orchestrates all steps and communication with services and domain objects.                          |
|                                      | ... retrieving the simulator instance?                          | AppStatusPlayer          | IE: knows and provides access to the simulator instance.                                                           |
|                                                     | ... retrieving station list?                                         | Simulator                | IE: maintains current simulation data, including all stations.                                                    |
| Step 2: get station list                               | ... obtaining the list of stations?                                   | Simulator                | IE: maintains and provides the current simulation state, including station data.                                 |
|                                                        | ... forwarding station list to UI?                                    | AddRailwayLineController | Controller: central point between the domain and UI layer.                                                       |
| Step 3: select station                                 | ... storing selected station temporarily?                             | AddRailwayLineUI         | IE: temporarily holds selections until confirmation.                                                             |
| Step 4: provide railway length                         | ... storing input values (length)?                                    | AddRailwayLineUI         | IE: gathers and retains data given by the user.                                                                  |
| Step 5: choose number of lines                         | ... prompting and storing the number of lines?                        | AddRailwayLineUI         | IE: manages input options for number of lines.                                                                   |
| Step 6: choose electrification                         | ... prompting and storing electrification option?                     | AddRailwayLineUI         | IE: manages input options for electrification.                                                                   |
| Step 7: confirms data                                  | ... instantiating a new railway line?                                 | RailwayLine              | Creator: object responsible for representing the concept of a railway line.                                      |
|                                                        | ... saving the new railway line to the map?                           | Simulator                | Creator: aggregates and manages domain objects like RailwayLine.                                                 |
|                                                        | ... confirming operation success to the user?                         | AddRailwayLineUI         | IE: final interaction point for feedback.                                                                        |

### Systematization

According to the rationale above, the following conceptual classes are promoted to software classes:

**Domain:**
* RailwayLine
* Station

**Other software classes (i.e., Pure Fabrication / Controller / IE):**
* AddRailwayLineUI
* AddRailwayLineController
* AppStatusPlayer
* Simulator

## 3.2. Sequence Diagram (SD)

## Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US008-SD-full.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/US008-CD.svg)