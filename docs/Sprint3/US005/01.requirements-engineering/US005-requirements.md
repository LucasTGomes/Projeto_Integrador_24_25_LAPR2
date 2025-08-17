# US005 - Build a Station

## 1. Requirements Engineering

### 1.1. User Story Description

As a Player, I want to build a station.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>	When built, a station consists of just one building, which can be upgraded with other buildings that can increase the station’s performance

>   All industrial and population sites within the radius of a station send (supply) and receive (demand) business through the station

>   When viewing a station, in addition to the buildings present, the cargo that is ready for collection and the cargo that needs to be delivered should also be displayed.


**From the client clarifications:**

> **Question:** What is the input data for this user story? Is there any input besides the type of the station?
>
> **Answer:** Position; Station type (Terminal, Station or Depot) and, in the case of the station, the center must be filled in. If the proposed is not accepted an alternative one must be entered.

> **Question:**  If overbuilding occurs, the program stops running and the game ends or simply gives an error message and asks again for the station construction place?
>
> **Answer:**  Overbuilding in the Editor is possible, the existing building is replaced for the new one; Overbuilding in the Simulator is NOT possible, the player gets a warning and games continues

> **Question:**  Should users have options to select different station types (Depot, Station, Terminal) based on the game rules?
>
> **Answer:** No, a player can build depots, stations and terminal as far he has available budget and there no overbuilding.

> **Question:** Is the budget the only concern to build a station, or does the player also needs to have other specific resources, like steel, etc.? Are resources included on the budget, or the budget represent only the player's monetary value?
> 
> **Answer:** Just the budget in a generic currency.

### 1.3. Acceptance Criteria

* **AC1:** Overbuilding is not possible.

### 1.4. Found out Dependencies

* There is a dependency on [US001 - Create a Map](../../US001/01.requirements-engineering/US001-requirements.md) as there must be a map before constructing a station.
* There is a dependency on [US002 - Add an Industry](../../US002/01.requirements-engineering/US002-requirements.md) and [US003- Add a City](../../US003/01.requirements-engineering/US003-requirements.md) as there needs to be at least a city or an industry in the range of the station for it to be built.
* There is a dependency on [US004 - Create a Scenario](../../US004/01.requirements-engineering/US004-requirements.md) as there must be a scenario before constructing a station.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * a location (where the station will be placed)

* Selected data:
    * nearest city for the name of the Station 
    * relative center position for a Station (NE, SE, NW, SW)
    * type of station (Terminal, Depot or Station)

**Output Data:**

* List of existing Stations (to prevent overbuilding)
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US005-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks