# US006 - Upgrade a Station

## 1. Requirements Engineering

### 1.1. User Story Description

As a Player, I want to upgrade a selected station with a building.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>	When built, a station consists of just one building, which can be upgraded with other buildings that can increase the station’s performance, improve train operation, facilitate train manoeuvrers, and increase the lifespan of cargo stored at the station.

>	Some of the buildings that can be used to upgrade stations are: telegraph (later telephone), café (small or large), customs, post office, hotel (small or large), silo, liquid storage.

**From the client clarifications:**

> **Question:** Is there a limit on the number of buildings a station can be upgraded with?
>
> **Answer:** No, there is no limit.

> **Question:** Does the upgrade from telegraph to telephone occur automatically once a certain year is reached?
>
> **Answer:** There are no automatic updates; When a new building is available, the player can buy it and then the previous building is replaced.

> **Question:** In the prompt, the example of the small hotel and large hotel is given as mutually exclusive facilities. Does this mean that all upgrades of the same type are always mutually exclusive? Or, for example, is it possible to have more than one liquid storage unit in the same station?
> 
> **Answer:** There are mutually exclusive buildings, such as the small restaurant and the large restaurant.
There are also buildings where the construction of one makes it impossible to build the other. For example, the telegraph was replaced by the telephone. Stations that already have a telegraph will keep it functioning until a telephone is built, which then replaces the telegraph. From the moment a telephone exists, it is no longer possible to build a telegraph.

> **Question** Is it possible to have multiple buildings of different types in the same station? For example, can we have a small café, a large hotel, and a post office at the same time?
> 
> **Answer** It is not possible to have multiple buildings of the same type (for example, you cannot have 3 grain silos).
Any combination of buildings is allowed, as long as the previously mentioned constraints are respected.


### 1.3. Acceptance Criteria

* There weren't any Acceptance Criteria presented.

### 1.4. Found out Dependencies

* The creation of this task depends on [US001 - Create a Map](../../US001/01.requirements-engineering/US001-requirements.md) since the map must exist before any station can be built or upgraded.
* There is a dependency on [US003 - Add a City](../../US003/01.requirements-engineering/US003-requirements.md) because after creating the map, a city must be added to provide a location for the station. 
* The creation of this task depends on [US004 - Create a Scenario](../../US004/01.requirements-engineering/US004-requirements.md) since the player must be playing in a scenario before any station can be built or upgraded.
* There is a dependency on [US005 - Build a Station](../../US005/01.requirements-engineering/US005-requirements.md), as a station must be built before it can be upgraded with additional buildings.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * selected Station to upgrade
    * type of building to upgrade the selected Station

* Selected data:
    * The list of available upgrades (based on the scenario and time restrictions)
    * current buildings at the station (to check for mutually exclusive or replacement building)

**Output Data:**

* Updated list of station buildings
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US006-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks

* | **Item**               | **Value**  |
  |------------------------|------------|
  | Depot Building Cost    | 50         |
  | Station Building Cost  | 100        |
  | Terminal Building Cost | 200        |

