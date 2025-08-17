# US003 - Add a City

## 3. Design

### 3.1. Rationale

| Interaction ID                              | Question: Which class is responsible for...                 | Answer            | Justification (with patterns)                                                    |
|:--------------------------------------------|:------------------------------------------------------------|:------------------|:---------------------------------------------------------------------------------|
| Step 1: asks to add a city                  | ... interacting with the actor?                             | AddCityUI         | Pure Fabrication: UI interaction, not part of the domain.                        |
|                                             | ... coordinating the User Story?                            | AddCityController | Controller: coordinates the application logic.                                   |
|                                             | ... obtaining the list of maps?                             | MapRepository     | IE: knows how to access and manage map data.                                     |
|                                             | ... transforming entities into DTOs?                        | AddCityMapper     | Pure Fabrication: transforms between domain objects and DTOs for data transport. |
|                                             | ... instantiating all mapDTOS to add to the list?           | MapDTO            |  Creator (GRASP): the DTO class is responsible for creating its own instances with provided data. Although not a domain entity, it encapsulates the creation of its own data structure.                      |
|                                             | ... providing the repositories?                             | Repositories      | Singleton that encapsulates access to multiple repositories (Pure Fabrication).  |
| Step 2: selects a map                       | ... keeping the selected map?                               | AddCityUI         | IE: stores user input data.                                                      |
| Step 3: provides city data                  | ... temporarily storing data (name, house block count, XY)? | AddCityUI         | IE: holds data until confirmation.                                               |
| Step 4: chooses house block type            | ... providing house block options?                          | AddCityUI         | IE: presents and stores user’s choice.                                           |
|                                             | ... storing house block type data?                          | AddCityUI         | IE: holds data until confirmation.                                               |
| Step 5: confirms data                       | ... instantiating the new city?                             | City              | Creator: domain entity “City” created with provided data.                        |
|                                             | ... retrieving the map by name?                             | MapRepository     | IE: knows how to retrieve maps by name (`getMapByName`).                         |
|                                             | ... adding the city to the map?                             | Map (entity)      | Creator: the aggregate maintains the list of cities.                             |
|                                             | ... persisting map changes?                                 | MapRepository     | IE: responsible for saving changes to storage.                                   |
|                                             | ... informing about the operation’s success?                | AddCityUI         | IE: responsible for providing user feedback.                                     |
|                                             | ... validating XY position availability?                    | MapRepository     | IE: knows spatial content of the maps. *(implicit, if applicable)*               |

### Systematization

According to the updated rationale, the following conceptual classes are promoted to software classes:

**Domain:**
* City
* Map (explicit)
* MapRepository


**Other software classes (i.e., Pure Fabrication / Controller / IE):**
* AddCityUI
* AddCityController
* AddCityMapper
* Repositories
* MapDTO (and related lists)

## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US003-SD-full.svg)

### Split Diagrams

The following diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses Interaction Occurrence (a.k.a. Interaction Use).

![Sequence Diagram - split](svg/US003-SD-split.svg)

### Get Map List Partial SD

![Sequence Diagram - Partial - Get Map List](svg/US003-SD-partial-get-map-list.svg)

### Get Repository Partial SD

![Sequence Diagram - Partial - Get Repository](svg/US003-SD-partial-get-repository.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/US003-CD.svg)