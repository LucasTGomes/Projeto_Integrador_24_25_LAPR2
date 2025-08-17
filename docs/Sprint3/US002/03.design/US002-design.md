# US002 - Add an Industry

## 3. Design

### 3.1. Rationale

| Interaction ID | Question: Which class is responsible for...                   | Answer                | Justification (with patterns)                                                   |
|:---------------|:--------------------------------------------------------------|:----------------------|:--------------------------------------------------------------------------------|
| Step 1:        | ... interacting with the actor?                               | AddIndustryUI         | Pure Fabrication: UI class handles user interaction.                            |                                                                                                                                         |
|                | ... obtaining the list of maps?                               | MapRepository         | IE: stores and manages map data.                                                |
| Step 3:        | ... converting domain map objects to DTOs for the UI?         | IndustryMapper        | Creator: converts domain data into DTOs to decouple UI from domain.             |
| Step 4:        | ... temporarily storing the user’s selected map?              | AddIndustryUI         | IE: UI keeps temporary session data.                                            |
| Step 4:        | ... providing valid industry types?                           | IndustryTypeEnum      | IE: centralizes predefined industry types.                                      |
| Step 5:        | ... handling user input for industry coordinates?             | AddIndustryUI         | Pure Fabrication: UI class handles user interaction.                            |
| Step 6:        | ... providing the list of industry types?                     | IndustryTypeEnum      | IE: enum containing fixed industry types.                                       |
| Step 7:        | ... storing the selected industry type?                       | AddIndustryUI         | IE: UI temporarily stores user choices.                                         |
| Step 8:        | ... filtering industries by selected type?                    | AddIndustryController | Low Coupling: performs query without tight coupling to UI.                      |
| Step 9:        | ... providing the detailed list of filtered industries?       | ListOfIndustriesEnum  | IE: holds a list of industries and their details.                               |
| Step 10:       | ... converting industry list to DTOs for UI display?          | IndustryMapper        | Creator: maps domain industry objects to DTOs to decouple layers      .         |
| Step 11:       | ... validating the addition and creating the industry object? | AddIndustryController | High Cohesion: centralizes validation and entity creation logic.                |
| Step 12:       | ... persisting the new industry in the map?                   | Map                   | Creator: entity responsible for managing map elements.                          |
| Step 13:       | ... notifying the UI about the success of the operation       | AddIndustryUI         | Pure Fabrication: responsible for visual feedback to the user.                  |


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* Industry 
* Map 
* IndustryDTO 
* MapDTO

Other software classes (i.e. Pure Fabrication) identified:

* AddIndustryUI 
* AddIndustryController 
* MapRepository 
* IndustryTypeEnum 
* ListOfIndustriesEnum 
* IndustryMapper 
* MapMapper


## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US002-SD-full.svg)

### Split Diagrams

The following diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses Interaction Occurrence (a.k.a. Interaction Use).

![Sequence Diagram - split](svg/US002-SD-split.svg)

**Add industry Partial SD**

![Sequence Diagram - Partial - Add industry](svg/US002-SD-partial-add-industry.svg)

**Get all industries types Partial SD**

![Sequence Diagram - Partial - Get all industries types](svg/US002-SD-partial-get-all-industries-types.svg)

**Get Maps List Partial SD**

![Sequence Diagram - Partial - Get Maps List](svg/US002-SD-partial-get-maps-list.svg)


## 3.3. Class Diagram (CD)

![Class Diagram](svg/US002-CD.svg)