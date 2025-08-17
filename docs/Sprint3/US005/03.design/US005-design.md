# US005 - Build a Station

## 3. Design

### 3.1. Rationale

| Interaction ID | Question: Which class is responsible for...                                          | Answer                 | Justification (with patterns)                                                                                                                               |
|:---------------|:-------------------------------------------------------------------------------------|:-----------------------|:------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Step 1         | ... interacting with the player?                                                     | BuildStationUI         | Pure Fabrication: The UI is the interface that handles all interactions with the player, so it must receive inputs and display outputs.                     |
|                | ... coordinating the process of building the station?                                | BuildStationController | Controller: The controller handles the requests from the UI and coordinates the necessary actions by calling the appropriate methods in the domain classes. |
|                | ... retrieving the current simulator for the player?                                 | SimulatorController    | IE: It gives access to the simulator currently in use by the player.                                                                                        |
| Step 2         | ... requesting station coordinates from the player?                                  | BuildStationUI         | Pure Fabrication: It is responsible for interacting with the player and gathering the necessary input.                                                      |
| Step 3         | ... checking if the location is available?                                           | Simulator              | IE: The scenario checks if there is already a station at the coordinates given by the player.                                                               |
|                | ... determining whether a station exists at the given coordinates?                   | Simulator              | IE: The simulator returns any existing station at the given location.                                                                                       |
| Step 4         | ... informing the player that the location is available and asking for station type? | BuildStationUI         | IE: This class manages all outputs to the player.                                                                                                           |
| Step 5         | ... providing the list of station types?                                             | StationTypeEnum        | IE: This enum defines the valid station types available for selection (Station, Terminal, Depot).                                                           |
| Step 6         | ... providing the list of center positions if the type is "Station"?                 | StationCenterEnum      | IE: This enum defines the valid station centers for selection.                                                                                              |              
|                | ... confirming that the center was correctly selected?                               | BuildStationUI         | Pure Fabrication: Confirms the input to the player before proceeding.                                                                                       |
| Step 7         | ... determining a name for the Station based on the nearest city?                    | Simulator              | IE: Builds the station name by identifying the nearest city to the selected location.                                                                       | 
|                | ... getting the nearest city based on the coordinates?                               | Simulator              | IE: The simulator gets the nearest city and their coordinates.                                                                                              | 
| Step 8         | ... showing suggested station name?                                                  | BuildStationUI         | IE: Presents the proposed name and requests user confirmation.                                                                                              | 
| Step 9         | ... confirming all data  ?                                                           | BuildStationUI         | Pure Fabrication: The player confirms, and the UI processes this confirmation.                                                                              | 
|                | ... coordinates the finalization of the station creation?                            | BuildStationController | Controller: coordinates the necessary actions by calling the appropriate methods in the domain classes.                                                     |
|                | ... for creating the station?                                                        | StationMapper          | Creator                                                                                                                                                     |
|                | ... for retrieving the attributes from the DTO                                       | StationDTO             | IE: stores all the information necessary for creating a station.                                                                                            |
|                | ... for storing the Station created?                                                 | Simulator              | IE : stores all the stations created.                                                                                                                       |
| Step 10        | ... informing that the station was successfully built?                               | BuildStationUI         | IE: Displays the success message to the player.                                                                                                             | 

### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* Station
* Simulator

Other software classes (i.e. Pure Fabrication) identified:

* BuildStationController
* BuildStationUI
* SimulatorController
* StationMapper
* StationDTO



## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US005-SD-full.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/US005-CD.svg)