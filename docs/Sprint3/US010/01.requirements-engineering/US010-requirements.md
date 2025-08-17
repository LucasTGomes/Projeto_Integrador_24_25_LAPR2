# US010 - Assign a Train to a Route

## 1. Requirements Engineering

### 1.1. User Story Description

As a Player, I want to assign a selected train to a route with a valid station and the respective list of cargoes to be picked up.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>   The simulator will enable the manager (or in the playful perspective, the player) to create a railway network composed of stations that serve cities and industries, lines connecting those stations, and trains that transport cargo between stations, according to a route defined by the manager.

>   Railway Lines allow the connection of two stations. In the context of this project, it is not intended to make a detailed graphical edition of the route, but only a topological representation of the connection between two stations.

>	In the simulator, the player/user acquires trains within the available budget and can put the train into service on a specific route. A route is a list of stations where the train passes, along which it loads (carriages) cargo at each station.

**From the client clarifications:**

> **Question:** Can multiple cargo types be assigned to the same train? Does a route have a limit of stations that can be assigned?
>
> **Answer:** yes; no;

> **Question:** About supply and demand, if a city and an industry are connected by train rails and are part of a train's route, if the industry generates more product than the city requires, what happens to the excess product?
>
> **Answer:** At the moment we wont address supply and demand. If a city needs a certain product, simply connect it to the respective industry by railway lines and assign a train to the route. Only after defining the economy of the game will we address the supply and demand topic.

### 1.3. Acceptance Criteria

### 1.4. Found out Dependencies

* There is a dependency on [US005 - Build a Station](../../US005/01.requirements-engineering/US005-requirements.md) as there needs to be at least two valid stations built to create a route.
* There is a dependency on [US008 - Build a Railway Line](../../US008/01.requirements-engineering/US008-requirements.md) as there needs to be railway line(s) that connect the desired stations of the route.
* There is a dependency on [US009 - Buy a Locomotive](../../US009/01.requirements-engineering/US009-requirements.md) as the player needs to own at least one train to be able to assign a route to it.
* There is a dependency on [US011 - Create a List of all Trains](../../US011/01.requirements-engineering/US011-requirements.md) as there needs to be a list of the player's trains for the player to select the desired train for route assignment.

### 1.5 Input and Output Data

**Input Data:**
	
* Selected data:
    * the Owned Trains List menu button
    * the desired train
    * the Starting Station of the route
    * the Ending Station of the Route
    * the "Assign Route" button

**Output Data:**

* Owned Trains List
* selected train information
* Route Assignment Tab
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US010-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks

* Only valid stations can be selected as the Starting Station and Ending Station of a route.