# US006 - Upgrade a Station

## 3. Design

### 3.1. Rationale

| Interaction ID | Question: Which class is responsible for...                                 | Answer                   | Justification (with patterns)                                                                                                                   |
|:---------------|:----------------------------------------------------------------------------|:-------------------------|:------------------------------------------------------------------------------------------------------------------------------------------------|
| Step 1         | ... interacting with the player?                                            | UpgradeStationUI         | Pure Fabrication:  The UI is the interface that handles all interactions with the player, so it must receive inputs and display outputs.        |
|                | ... coordinating the process of upgrading a station?                        | UpgradeStationController | The controller handles the requests from the UI and coordinates the necessary actions by calling the appropriate methods in the domain classes. |
|                | ... knowing the player's current game status?                               | Simulator                | IE: It holds and manages the active status of the player, including references to their current progress.                                       |
|                | ... retrieving the current simulator for the player?                        | SimulatorController      | The controller handles the requests from the UI and coordinates the necessary actions by calling the appropriate methods in the domain classes. |
| Step 2         | ... providing the current simulation year?                                  | Scenario                 | IE: Responsible for maintaining and providing the current year, with high cohesion in managing time-related rules.                              |
| Step 3         | ... knowing the current buildings of the station?                           | Station                  | IE: Owns and manages the list of current buildings, ensuring high cohesion within the station entity.                                           |
| Step 4         | ... retrieving all possible building types?                                 | BuildingTypeEnum         | IE: Defines all possible building types as a static reference, supporting low coupling with runtime logic.                                      |
| Step 5         | ... creating building instances from building types?                        | UpgradeStationController | Controller: Creates Building instances from BuildingTypeEnum values, maintaining high cohesion in the upgrade preparation process.              |
| Step 6         | ... filtering available buildings based on year and existing buildings?     | UpgradeStationController | Controller: Applies filtering logic using the current year and existing buildings, ensuring high cohesion in upgrade validation.                |
| Step 7         | ... converting filtered buildings to DTOs for display?                      | BuildingMapper           | DTO / Low Coupling: Converts Building objects to BuildingDto for UI presentation, reducing coupling between domain and presentation layers.     |
| Step 8         | ... informing the player of available buildings?                            | UpgradeStationUI         | Pure Fabrication / DTO: Displays the list of available buildings using BuildingDto, facilitating efficient data transfer.                       |              
| Step 9         | ... requesting the player's choice of building type?                        | UpgradeStationUI         | Pure Fabrication: Handles user interaction to collect the selected building type.                                                               |
| Step 10        | ... storing the selected building type?                                     | UpgradeStationUI         | IE / Low Coupling: Temporarily stores the selected building type, minimizing coupling with domain logic.                                        | 
| Step 11        | ... requesting the player's confirmation to proceed?                        | UpgradeStationUI         | Pure Fabrication: Manages user confirmation requests.                                                                                           | 
| Step 12        | ... checking if the selected building replaces an existing one?             | UpgradeStationController | Controller / Polymorphism: Evaluates replacement rules using BuildingTypeEnum, allowing polymorphic behavior for different building types.      | 
| Step 13        | ... informing the player about the replacement and requesting confirmation? | UpgradeStationUI         | Pure Fabrication: Notifies the player of a potential replacement and collects confirmation.                                                     | 
| Step 14        | ... showing a final confirmation screen with upgrade data?                  | UpgradeStationUI         | Pure Fabrication / DTO: Displays upgrade details (e.g., cost, type) using BuildingDto, ensuring efficient data transfer.                        |
| Step 15        | ... finalizing the upgrade operation?                                       | UpgradeStationController | Controller: Adds the building to the station and deducts the cost from the simulator, maintaining high cohesion.                                |              
| Step 16        | ... informing the player that the upgrade was successful?                   | UpgradeStationUI         | Pure Fabrication: Provides feedback to the player after the upgrade is completed.                                                               |


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* **Player**: Represents the actor interacting with the system
* **Simulator**: Maintains the state of the game world, including stations and their upgrades, and provides necessary game information
* **Scenario**: Applies game rules related to station upgrades, such as availability of upgrades based on the current year and exclusivity or replacement rules between buildings.
* **Station**: Represents a domain entity containing information about a station, including its current buildings and coordinates.
* **Building**: Represents a specific building instance with type and availability details, supporting polymorphic behavior.
* **BuildingTypeEnum**: Defines all possible building types as a static reference for the system

Other software classes (i.e. Pure Fabrication) identified:

* **UpgradeStationController**: Coordinates the upgrade process by managing interactions between the UI and domain classes, checking if upgrades are allowed and handling building replacements.
* **UpgradeStationUI**: Handles all interactions with the player related to upgrading a station (input/output), such as requesting building types, confirmations, and displaying messages.
* **SimulatorController**: Coordinates access to the Simulator instance for the player's session, ensuring low coupling.
* **


## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US006-SD-full.svg)

### Split Diagrams

The following diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses Interaction Occurrence (a.k.a. Interaction Use).

![Sequence Diagram - split](svg/US006-SD-split.svg)

**(title) Partial SD**

![Sequence Diagram - Partial - Get Task Category List](svg/US006-SD-partial-get-task-category-list.svg)

(...)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/US006-CD.svg)