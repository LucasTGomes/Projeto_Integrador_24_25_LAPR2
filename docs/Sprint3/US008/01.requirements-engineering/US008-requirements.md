# US008 - Build a Railway Line

## 1. Requirements Engineering

### 1.1. User Story Description

As an player, I want to build a railway line between two stations.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

> There are three types of stations (...): Depots (...), Stations (...), and Terminals (...).

> A line has a certain length, can be single or double, and can be electrified (or not).


**From the client clarifications:**

> **Question:** Does the type of station affect the type of railway lines that can be built?
>
> **Answer:** No

> **Question:** How are the characteristics (track width, electrification, ...) of the railway lines are requested to the player when creating them?
>
> **Answer:** The line can be single or double; it can also be electrified or not; the distance between two stations S1 and S2, located at positions (x1,y1) and (x2,y2) respectively, can be entered, but the distance cannot be less than the Euclidean distance between the coordinates of the stations.

> **Question:** If there is a need to create lines with different characteristics between the same stations, how are they represented on the map without overlapping? Can there be redundant railway lines of the same type between the same stations?
>
> **Answer:** There cannot be more than one line between a pair of stations, but the existing line can be upgraded (doubled or electrified) as long as the value of the difference is spent.uble, electrified (y/n), the minimun distance between this the Manhatan Distance that can be calculated with the formula |x1-x2|


### 1.3. Acceptance Criteria

* **AC1:** The player should choose the stations from a list of registered stations.

### 1.4. Found out Dependencies

* There is a dependency on [US005 - Build a station](../../US005/01.requirements-engineering/US005-requirements.md) as there must be at least two stations to build a railway line.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * railway line length
	
* Selected data:
    * two registered stations 
    * number of railway lines
    * type of the railway lines

**Output Data:**

* List of registered stations
* List of the number of railway lines
* List of the type of the railway lines
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US008-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks

* The following table shows the values for the items that can be purchased:

| **Item**                      | **Value** |
|-------------------------------|-----------|
| Single Track Cell             | 6         |
| Double Track Cell             | 9         |
| Single Track Electrified Cell | 11        |
| Double Track Electrified Cell | 14        |