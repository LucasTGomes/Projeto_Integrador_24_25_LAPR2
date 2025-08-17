# US011 - Create a List of all Trains

## 3. Design

### 3.1. Rationale

| Interaction ID | Question: Which class is responsible for...        | Answer                 | Justification (with patterns)                                                                                                       |
|:---------------|:---------------------------------------------------|:-----------------------|:------------------------------------------------------------------------------------------------------------------------------------|
| Step 1         | ... interacting with the player?                   | ListTrainsUI           | Pure Fabrication: The UI is responsible for handling initial interactions with the player, like initiating the request to list trains. |
| Step 2         | ... coordinating the process of listing trains?    | ListTrainsController   | Controller: Follows the Controller pattern to coordinate the execution of the use case and delegate tasks to the appropriate classes. |
| Step 3         | ... knowing the current player's game status?      | AppPlayerStatus        | Information Expert: AppPlayerStatus knows what player is logged in and their current state.                                         |
| Step 4         | ... retrieving the current simulator for the player? | AppPlayerStatus       | Information Expert: This class is responsible for providing the running simulator for the current player.                           |
| Step 5         | ... providing the simulator's list of trains?      | Simulator              | Information Expert: The Simulator holds and manages the list of trains and is responsible for returning this data when requested.    |
| Step 6         | ... grouping and sorting the trains by type/name?  | ListTrainsController   | High Cohesion & Low Coupling: The logic for manipulating and preparing the data for display resides in the Controller.               |
| Step 7         | ... preparing the final list to display?           | ListTrainsController   | Controller: Prepares the processed data and passes the final result to the UI for display.                                          |
| Step 8         | ... displaying the data and success message?       | ListTrainsUI           | Pure Fabrication: The UI is responsible for presenting the final data to the player, confirming the success of the operation.        |
### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* **Player**: Represents the actor interacting with the system.
* **Simulator**: Manages train-related domain logic and provides the list of available trains in the system.
* **Train**: Represents a domain entity, which could aggregate other components (e.g., `Locomotive`, `Cargo`).
* **Locomotive**: Represents the part of the train responsible for pulling and powering the movement.
* **Cargo**: Represents freight or items carried within the `Train`.

Other software classes (i.e. Pure Fabrication) identified:

* **ListTrainsUI**: Handles user interactions, such as initiating the request, displaying the results, and confirming the success of the operation.
* **ListTrainsController**: Coordinates the use case, interacts with other objects like `AppPlayerStatus` and `Simulator`, and handles logic such as grouping and sorting trains.
* **AppPlayerStatus**: Pure Fabrication responsible for tracking the current state of the player and bridging application-specific needs between the UI and the domain.

## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US011-SD-full.svg)



## 3.3. Class Diagram (CD)

![Class Diagram](svg/US011-CD.svg)