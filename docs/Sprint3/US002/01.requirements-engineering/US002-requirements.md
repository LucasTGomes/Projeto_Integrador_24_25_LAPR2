# US002 - Add an Industry

## 1. Requirements Engineering

### 1.1. User Story Description

As an Editor, I want to add an industry in a position XY of the selected map.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>   The Map Editor allows you to create rectangular maps and place static elements on the map. Elements can be cities or industries. 

>	As for industries, there are three different types:
>   * Primary sector industries (...)
>   * Transforming industries (...)
>   * Mixed industries (...)


>   Technological Restrictions - for example, which locomotives or industries are available in the scenario;

**From the client clarifications:**

> **Question:** When adding a new industry to a map, is there any other necessary input aside from position and industry type?
>
> **Answer:** No.

> **Question:** As an editor, when adding a new factory, do I need to check for overbuild?
> 
> **Answer:** Yes.

### 1.3. Acceptance Criteria

* **AC1:** Overbuilding is not possible.

### 1.4. Found out Dependencies

* There is a dependency on [US001 - Create a Map](../../US001/01.requirements-engineering/US001-requirements.md) as there must be at least one map to add an industry.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * a location (where the industry will be placed)
    * industry type (Primary, Transforming or Mixed)
	
* Selected data:
    * selected map

**Output Data:**

* List of all the maps created
* List of existing industries (to prevent overbuilding)
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US002-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks