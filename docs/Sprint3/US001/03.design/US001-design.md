# US001 - Create a Map

## 3. Design

### 3.1. Rationale

| Interaction ID               | Question: Which class is responsible for... | Answer              | Justification (with patterns)                                                                                 |
|:-----------------------------|:--------------------------------------------|:--------------------|:--------------------------------------------------------------------------------------------------------------|
| Step 1:asks to create a map  | ... interacting with the actor?             | CreateMapUI         | Pure Fabrication: there is no reason to assign this responsibility to any existing class in the Domain Model. |
|                              | ... create the DTO?                         | CreateMapUI         | Low Coupling: creates a Data Transfer Object                                                                  |
|                              | ... coordinating the US?                    | CreateMapController | Controller                                                                                                    |
|                              | ... accessing repositories?                 | Repositories        | Pure Fabrication + IE: Centralizes access to repositories                                                     |
| Step 2: types requested data | ... storing input data                      | CreateMapUI         | IE: Responsible for keeping user input.                                                                       |
| Step 3: confirms data        | ... instantiating a new map?                | MapMapper           | Pure Fabrication + Creator: Creates a new map.                                                                |
|                              | ... turning DTO int attributes?             | MapDTO              | IE: Has all the data that has to give to the Mapper.                                                          |
|                              | ... validating the map                      | MapRepository       | IE: Validates data integrity                                                                                  |
|                              | ... persisting the map?                     | MapRepository       | IE: Manages database operations for maps.                                                                     |
|                              | ... informing operation success?            | CreateMapUI         | IE: is responsible for user interactions.                                                                     |

### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* Map

Other software classes (i.e. Pure Fabrication) identified:

* CreateMapUI
* CreateMapController
* Repositories
* MapRepository
* MapMapper
* MapDTO

## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US001-SD-full.svg)


## 3.3. Class Diagram (CD)

![Class Diagram](svg/US001-CD.svg)