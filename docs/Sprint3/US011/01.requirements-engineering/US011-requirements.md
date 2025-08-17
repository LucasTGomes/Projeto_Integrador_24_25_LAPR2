# US011 - Create a List of all Trains

## 1. Requirements Engineering

### 1.1. User Story Description

As a Player, I want to list all trains.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>	Trains are composed of locomotives and carriages. The locomotives provide traction to the composition (train) and can be of different types, namely, run by steam, diesel, and electricity. Note that electric locomotives require electrified lines. The locomotives are characterized by several technical aspects, such as power, acceleration, top speed, start year of operation, and acquisition price. 

>	The carriages are distinguished by the type of cargo they can transport (e.g., passengers, mail, coal, iron ore, steel, cars) and, in the context of the simulator, they have no acquisition cost. 

**From the client clarifications:**

> **Question:** On these User Story I want to list all the trains available on the game to buy, or I want to list all the trains that i had already bought?
>
> **Answer:** The ones you bought.

### 1.3. Acceptance Criteria

* **AC1:** The display of trains must include the locomotive and the current cargoes
* **AC2:** The trains should be grouped by locomotive type and then listed alphabetically by name.

### 1.4. Found out Dependencies

* The creation of this task depends on [US009 - Buy a Locomotive](../../US009/01.requirements-engineering/US009-requirements.md) as there must exist at least one train for this task to be initiated.
* The creation of this task depends on [US010 - Assign a Train to a Route](../../US010/01.requirements-engineering/US010-requirements.md) to ensure that the trains have assigned routes and cargo information.

### 1.5 Input and Output Data

**Input Data:**
* Selected data:
    * List of all trains

**Output Data:**
* List of all trains that the player bought
* Description of each train
* (In)Success of the operation


### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US011-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks

* Only the trains available for that scenario will be listed.