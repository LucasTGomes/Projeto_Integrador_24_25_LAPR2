# US001 - Create a Map

## 1. Requirements Engineering

### 1.1. User Story Description

As an Editor, I want to create a map with a size and a name.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>   The Map Editor allows you to create rectangular maps and place static elements on the map.

**From the client clarifications:**

> **Question:** The map size can be a real number or it must be an integer?
>
> **Answer:** The map is a set of cells, similar to a spreadsheet. The coordinates are integers (row and column, or alternatively X and Y)

> **Question:** Are there minimum and maximum values for size? Are there standard ratio or max/min ratio for map size?
> 
> **Answer:** The number needs to be a positive on; there is no maximum, it's up to the editor to decide

> **Question:** Considering the map will need to accommodate multiple cities,industries and stations with their respective connections, would it be acceptable to establish a minimum map size like 20x20 or 50x50? A smaller size might not provide enough space for meaningful simulation elements. 
>
> **Answer:** Yes, you can define a minimum;

> **Question:** Can we also suggest to the editor the default map size of 100x100 or another one that you indicate to us?
> 
> **Answer:** yes, you can suggest a default size.


### 1.3. Acceptance Criteria

* **AC01:** The maps dimensions are positive integers
* **AC02:** Map name should be a valid file name.
* **AC03:** The maps should have a scale that states the size of cell map in kms.

### 1.4. Found out Dependencies

* Nothing

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * map name
    * map sizeX
    * map sizeY
    * scale

**Output Data:**

* Confirmation request for map creation
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US001-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks