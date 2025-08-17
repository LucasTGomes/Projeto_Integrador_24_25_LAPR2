# US007 - See a Station's Details

## 1. Requirements Engineering

### 1.1. User Story Description

As a Player, I want to list all the stations to select one to see its details, including the existing building and the demand/supply cargoes.
### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>	(...) a simulation tool that will allow the user to define and interact with the operation of a railway network (including lines, stations, and trains)

>   There are three types of stations (...): Depots (...), Stations (...), and Terminals (...). Their cost and economic radius distinguish the stations.

>   All industrial and population sites within the radius of a station send (supply) and receive (demand) business through the station. By adding the supply and demand for cargoes from the industry and population in a range, the supply and demand for the station are determined.

>   When built, a station consists of just one building, which can be upgraded with other buildings that can increase the station’s performance, improve train operation, facilitate train manoeuvrers, and increase the lifespan of cargo stored at the station.

>   Some of the buildings that can be used to upgrade stations are: telegraph (later telephone), café (small or large), customs, post office, hotel (small or large), silo, liquid storage.

>   When viewing a station, in addition to the buildings present, the cargo that is ready for collection and the cargo that needs to be delivered should also be displayed.

**From the client clarifications:**

> **Question:** This user story says it wants to list all stations in order to select one. Shouldn't the system rather return a list of all stations to allow selection, instead of listing them directly, since that would already be covered in US05?
>
> **Answer:** I believe I did not fully understand your question. US05 is intended to create a station, while US07 aims to list and select a station in order to view its details.

> **Question:** When the user selects an existing station, does it automatically show all the associated info to that station or the user selects the station then has to select the required option ? eg: 'show details'
>
> **Answer:** That's a matter of UX/UI, each team can decide what works best.

> **Question:** Should the list be sorted in any particular way? (e.g., by name, by cargo volume, etc.)?
>
> **Answer:** To be determined

> **Question:** Will the player be able to apply filters to the list? If so, which ones would be useful? (e.g., only active ones, by type, by region…)?
>
> **Answer:** To be determined

> **Question:** What information should be visible directly in the list? Just the station name, or also other details like type, location, and operational status (active/inactive), etc.?
>
> **Answer:** Name and a summary of available cargos to be collected and the ones that are demanded

> **Question:**  Besides the existing buildings and demand/supply cargo, are there any other details that should be shown when viewing a station's information? For example, location, capacity, or operational status?
>
> **Answer:** Available cargos to be collected and the ones that are demanded

### 1.3. Acceptance Criteria

* nothing

### 1.4. Found out Dependencies

* There is a dependency on [US005 - Build a station](../../US005/01.requirements-engineering/US005-requirements.md) as there must be at least one station built to see its details.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:

* Selected data:
    * a station

**Output Data:**

* List of all stations
* All station selected details
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US007-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks