# US004 - Create a Scenario

## 1. Requirements Engineering

### 1.1. User Story Description

As an Editor, I want to create a scenario for a selected map.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>	The Scenario Editor must allow the user to define the restrictions and conditions for using a given map, namely:
>   <br>(...)
>   * Technological Restrictions - for example, which locomotives or industries are available in the scenario;
>   * Historical Restrictions - historical events that make sense in the scenario and change the operating conditions of the simulator.

**From the client clarifications:**

### 1.3. Acceptance Criteria

* AC1: Definition of the behaviour of ports, which cargoes they import/export and/or transform;

* AC2: Definition of the available locomotion types (steam, diesel, and/or
  electric).

* AC3: (Re)Definition of the factors that alter the generation (frequency)
  of generating industries

### 1.4. Found out Dependencies

* There is a dependency on [US001 - Create a Map](../../US001/01.requirements-engineering/US001-requirements.md) as there must be at least one map to create a scenario.
* There is a dependency on [US002 - Add an Industry](../../US002/01.requirements-engineering/US002-requirements.md), since industries must be added to the map before they can be included in a scenario.
* There is a dependency on [US003 - Add a City](../../US003/01.requirements-engineering/US003-requirements.md), because cities must already exist on the map for the Editor to incorporate them into the scenario.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * scenario name
    * year
    * available locomotives
    * available industries
    * historical restrictions 
	
* Selected data:
    * selected map

**Output Data:**

* List of all the maps created
* New scenario saved and linked to the selected map.
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US004-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks