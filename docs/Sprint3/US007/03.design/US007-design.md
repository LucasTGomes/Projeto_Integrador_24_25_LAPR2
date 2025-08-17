# US007 - View Station Details

## 3. Design

### 3.1. Rationale

| Interaction ID                        | Question: Which class is responsible for...                     | Answer                   | Justification (with patterns)                                                                                      |
|:-------------------------------------|:----------------------------------------------------------------|:-------------------------|:-------------------------------------------------------------------------------------------------------------------|
| Step 1: asks for all stations list   | ... interacting with the actor?                                 | StationDetailsUI          | Pure Fabrication: handles user interaction; not part of the domain model.                                         |
|                                      | ... coordinating the User Story?                                | StationDetailsController  | Controller: coordinates the user story logic.                                                                     |
|                                      | ... retrieving the simulator instance?                          | SimulatorController       | Information Expert: provides access to the current simulator instance.                                            |
|                                      | ... retrieving the list of stations?                            | Simulator                 | Information Expert: maintains and provides data about the simulation, including stations.                         |
|                                      | ... converting Station to StationDTO?                           | StationDetailsMapper      | Pure Fabrication: responsible for transforming domain objects to DTOs (separation of concerns).                   |
|                                      | ... instantiating StationDTOs?                                  | StationDTO                | Creator (GRASP): responsible for creating its own instances with provided data.                                   |
| Step 2: selects a station            | ... storing the selected station?                               | StationDetailsUI          | Information Expert: handles temporary data and user input.                                                       |
| Step 3: gets station details         | ... retrieving the details of a station?                        | StationDTO                | Information Expert: provides the station details encapsulated for the UI.                                        |
|                                      | ... displaying the station detail and success message?          | StationDetailsUI          | Information Expert: interacts directly with the user.                                                             |

### 3.2. Systematization

According to the rationale above, the following conceptual classes are promoted to software classes:

**Domain:**
- Station
- Simulator

**Other software classes (i.e., Pure Fabrication / Controller / IE):**
- StationDetailsUI
- StationDetailsController
- SimulatorController
- StationDetailsMapper
- StationDTO


## 3.2. Sequence Diagram (SD)

## Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US007-SD-full.svg)

## Split Diagrams

The following diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses Interaction Occurrence (a.k.a. Interaction Use).

![Sequence Diagram - split](svg/US007-SD-split.svg)

## Get Station List Partial SD

![Sequence Diagram - Partial - Get Station List](svg/US007-SD-partial-get-station-list.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/US007-CD.svg)