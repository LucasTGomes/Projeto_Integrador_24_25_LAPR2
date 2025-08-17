# US003 - Add a City

## 1. Requirements Engineering

### 1.1. User Story Description

As an Editor, I want to add a city in a position XY of the selected map, with a name and a positive number of house blocks.
### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>	A city bears a name, a location (with XY coordinates on the map), and a set of blocks that represent housing.

> In the simulator’s context, cities generate and consume passengers and mail, but they also consume final products (e.g., food, textiles, cars).

**From the client clarifications:**

> **Question:** What is the purpose and meaning of the "City Tag"?
>
> **Answer:** It's a label that would appear in the map if a GUI is considered.

> **Question:** Does the city have a specific radius for some functionality or is the city creation just figurative?
> 
> **Answer:** No, it's the center, that can be useful if the positions for the House Blocks as randomly generated.

> **Question:** Does that influence passenger statistics or will there be no statistics for a specific city?
>
> **Answer:** The statistics will about stations and the railroad network not about cities.

> **Question:** According to User Story 3, dear client, can the city name contain spaces in its designation?
> 
> **Answer:** Yes, it can — "Torres Novas", for example.

> **Question:** According to User Story 3, should the city name be unique within the same map?
>
> **Answer:** It can be repeated, but it may become confusing for players — the editor should be alerted to this situation.

> **Question:** Is there a minimum or maximum number of house blocks that can be assigned?
>
> **Answer:** The number needs to be a positive on; there is no maximum, it's up to the editor to decide.

> **Question:** Is it possible for a city to be destroyed by a natural disaster or a war? If so, is it necessary to create a mechanism to remove the city from the map and create a new one to transfer the active elements from the first one(people, mail, ...)?
>
> **Answer:** A city can be removed in edit mode, but not in simulation mode.

### 1.3. Acceptance Criteria

* AC1: A city name cannot have special characters or digits.
* AC2: The house blocks can be assigned manually or automatically (randomly around the city tag position accordingly to normal distribution)

### 1.4. Found out Dependencies

* There is a dependency on [US001 - Create a Map](../../US001/01.requirements-engineering/US001-requirements.md) as there must be at least one map to add a city.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * a city name
    * a city XY position
    * a number of house blocks

* Selected data:
    * a map
    * a way how house blocks can be applied

**Output Data:**

* List of all the maps created
* list of how house blocks can be applied
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US003-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks