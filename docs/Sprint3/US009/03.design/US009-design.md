# US009 - Buy a Locomotive

## 3. Design

### 3.1. Rationale

| Interaction ID                                 | Question: Which class is responsible for...                | Answer                  | Justification (with patterns)                                                                                 |
|:-----------------------------------------------|:-----------------------------------------------------------|:------------------------|:--------------------------------------------------------------------------------------------------------------|
| Step 1: asks for list of available locomotives | ... interacting with the actor?                            | BuyLocomotiveUI         | Pure Fabrication: there is no reason to assign this responsibility to any existing class in the Domain Model. |
|                                                | ... coordinating the US?                                   | BuyLocomotiveController | Controller                                                                                                    |
|                                                | ... knowing the current simulator (scenario in execution)? | SimulatorController     | IE: knows the application data regarding the player.                                                          |
|                                                | ... knowing the scenario?                                  | Simulator               | IE: knows its own data.                                                                                       |
|                                                | ... knowing the available locomotives to show?             | Scenario                | IE: knows its own data.                                                                                       |
| Step 2: selects desired locomotive             | ... saving the selected locomotive type?                   | BuyLocomotiveUI         | IE: is responsible for keeping inputted data.                                                                 |
| Step 3: asks to buy the locomotive             | ... requesting confirmation?                               | BuyLocomotiveUI         | IE: is responsible for user interactions.                                                                     |
| Step 4: confirms the command                   | ... instantiating a new locomotive?                        | LocomotiveMapper        | Creator: creates the locomotives owned by the player in that simulation.                                      |
|                                                | ... saving the created locomotive?                         | Simulator               | IE: owns all the player's locomotives for that simulation.                                                    |
|                                                | ... informing operation success?                           | BuyLocomotiveUI         | IE: is responsible for user interactions.                                                                     | 

### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* Locomotive
* Scenario
* Simulator

Other software classes (i.e. Pure Fabrication) identified:

* BuyLocomotiveUI
* BuyLocomotiveController
* SimulatorController
* LocomotiveMapper
* LocomotiveDTO


## 3.2. Sequence Diagram (SD)

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/US009-SD-full.svg)


## 3.3. Class Diagram (CD)

![Class Diagram](svg/US009-CD.svg)