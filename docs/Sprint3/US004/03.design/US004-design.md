# US004 - Create a Scenario

## 3. Design

### 3.1. Rationale

| Interaction ID                    | Question: Which class is responsible for...        | Answer                   | Justification (with patterns)                                                                                                     |
|:----------------------------------|:---------------------------------------------------|:-------------------------|:----------------------------------------------------------------------------------------------------------------------------------|
| Step 1: asks to create a Scenario | ... interacting with the actor?                    | CreateScenarioUI         | Pure Fabrication: it is responsible for handling user interaction.                                                                |
|                                   | ... coordinating the US?                           | CreateScenarioController | Controller: centralizes control logic and delegates tasks to the appropriate classes.                                             |
| Step 2                            | ... retrieving available maps?                     | MapsRepository           | IE: specializes in accessing the available maps.                                                                                  |
| Step 3                            | ... managing selected map data?                    | CreateScenarioUI         | IE: maintains the state of selected data during user interaction.                                                                 |
| Step 4                            | ... retrieving cargo types?                        | CargoEnum                | HC: is responsible for listing or providing access to cargo types.                                                                |
| Step 5                            | ... managing selected cargo data?                  | CreateScenarioUI         | IE: manages cargo types in the context of user interaction.                                                                       |
|                                   | ... retrieving locomotion types?                   | LocomotionTypeEnum       | HC: is responsible for listing or retrieving available locomotion types.                                                          |
| Step 6                            | ... managing locomotion type data?                 | CreateScenarioUI         | IE: interface that maintains locomotion types selected or defined by the user.                                                    |
| Step 7                            | ... retrieving industry types?                     | IndustryTypeEnum         | HC: is responsible for listing/retrieving all available industry types.                                                           |
| Step 8                            | ... creating IndustryGenerationFactor instances?   | IndustryGenerationFactor | Creator: this class holds generation factors and is the most appropriate to manage their creation.                                |
| Step 9                            | ... creating and associating a Scenario?           | Scenario                 | Creator: it has all the necessary data for instantiating and validating scenarios.                                                |
|                                   | ... validating maps and scenarios?                 | MapsRepository           | HC: is responsible for validating scenarios based on available maps.                                                              |
| Step 10                           | ... storing scenario data persistently?            | MapsRepository           | IE: repository specialized in persisting new scenarios linked to maps.                                                            |
| Step 11                           | ... informing operation success?                   | CreateScenarioUI         | IE: responsible for showing messages and feedback to the user.                                                                    |
### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

- **Map**: Represents the geographic layout of the game, including routes and stations.
- **Scenario**: Defines the playable environment, including goals, resources, and initial state.
- **Port**: Represents a terminal for loading/unloading cargo, connecting land and sea transportation.

Other software classes (i.e. Pure Fabrication) identified:

- **CreateScenarioUI**: Handles user interaction for creating scenarios.
- **CreateScenarioController**: Coordinates the logic for creating scenarios, connecting the UI to the domain.
- **Repositories**: Manages data persistence and retrieval.
    - **MapsRepository**: Handles storage and retrieval of map-related data.
- **Enums**: Define fixed sets of constants or categories:
    - **CargoEnum**: Lists possible cargo types.
    - **LocomotionTypeEnum**: Lists possible locomotion types.
    - **IndustryTypeEnum**: Lists industry categories.
- **IndustryGenerationFactor**: Represents factors affecting industry resource generation.
- **CargoType**: Defines cargo generation.
- **LocomotionType**: Defines attributes of locomotion types (e.g. steam).
- **IndustryFactors**: Encapsulates parameters influencing industry behavior.


## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US004-SD-full.svg)

### Split Diagrams

The following diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses Interaction Occurrence (a.k.a. Interaction Use).

![Sequence Diagram - split](svg/US004-SD-split.svg)

**Partial SD -- Get Map Repository**

![Sequence Diagram - Partial - Get Map Repository](svg/US004-SD-split-get-map-repository.svg)

**Partial SD -- Get Industry List**

![Sequence Diagram - Partial - Get Industry List](svg/US004-SD-split-get-industry-list.svg)

**Partial SD -- Create Scenario**

![Sequence Diagram - Partial - Create Scenario](svg/US004-SD-split-create-scenario.svg)

**Partial SD -- Increase Production**

![Sequence Diagram - Partial - Increase Production](svg/US004-SD-split-increase-production-rate.svg)


## 3.3. Class Diagram (CD)

![Class Diagram](svg/US004-CD.svg)