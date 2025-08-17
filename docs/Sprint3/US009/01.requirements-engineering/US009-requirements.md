# US009 - Buy a Locomotive

## 1. Requirements Engineering

### 1.1. User Story Description

As a Player, I want to buy a locomotive.

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

>   Technological Restrictions - for example, which locomotives or industries are available in the scenario;

>   The locomotives are characterized by several technical aspects, such as power, acceleration, top speed, start year of operation, and acquisition price.

>   In the simulator, the player/user acquires trains within the available budget and can put the train into service on a specific route.

**From the client clarifications:**

> **Question:** Will there be any standard values for prices and revenue?
> 
> **Answer:** There will be default values set for everything, such as prices, dates, city sizes, and more. However, the player will have the option to customize and define the values they prefer to use.

> **Question (Original):** Verifiquei que na US em referencia existe uma dependencia referente a uma lista de locomotivas disponíveis para o cenário e data atual. No entanto, não encontrei nenhuma User Story específica que trate da construção ou exibição dessa lista. Essa funcionalidade de listagem será detalhada em uma US futura?
> 
> **Question (Translated):** I noticed in the US in question a dependency about a list of locomotives available for the scenario and current date. However, I didn't find any User Story specifically for the construction or display of said list. Will this functionality be clarified in a future US?
>
> **Answer:** The locomotives that will be presented in the selection list are restricted to the current date and any restrictions that may have been defined in the scenario. The presentation of the list of locomotives is part of US09.

> **Question:** Can a player buy the same train multiple times?
> 
> **Answer:** the same type of locomitve, yes; but these locomotives will have unique identification (like a plate or a serial number)

> **Question:** Is there a limit to how many trains a player can own, like a inventory that can get full?
> 
> **Answer:** there is no physical limit, just the available memory.

> **Questions:**
> * **1:** How is the availability of locomotives determined?
> * **2:** Monetary data is expressed in any particular currency?
> * **3:** What happens if the player does not have enough budget to buy a locomotive?
> * **4:** Is there a limit to the number of locomotives a player can buy?
> * **5:** Why is the current date required when buying a locomotive?
> 
> **Answers:**
> * **1:** Each locomotive model has a one-year entry into service period, after which it becomes available for purchase.
> * **2:** An abstract one.
> * **3:** He can't buy! Bonds and loans will not be considered right now.
> * **4:** No limit.
> * **5:** Already answered in the first point.

### 1.3. Acceptance Criteria

* **AC1:** The player should choose the locomotive from a list of available locomotives for the scenario as well as a current date.

### 1.4. Found out Dependencies

* There is a dependency on [US004 - Create a Scenario](../../US004/01.requirements-engineering/US004-requirements.md) as the technological restrictions affect which trains are available to the player.

### 1.5 Input and Output Data

**Input Data:**
	
* Selected data:
    * the Train Store menu button
    * the desired train
    * the purchase confirmation button

**Output Data:**

* List of trains available for purchase
* Description of selected train.
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US009-SSD.svg)

**_Other alternatives might exist._**

### 1.7 Other Relevant Remarks

* The created train stays in a "unassigned" state until it is assigned to a valid route ([US010 - Assign a Train to a Route](../../US010/01.requirements-engineering/US010-requirements.md)).