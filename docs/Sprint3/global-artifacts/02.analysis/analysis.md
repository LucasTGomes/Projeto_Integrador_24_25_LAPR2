# OO Analysis

The construction process of the domain model is based on the client specifications, especially the nouns (for _concepts_) and verbs (for _relations_) used.

## Rationale to identify domain conceptual classes
To identify domain conceptual classes, start by making a list of candidate conceptual classes inspired by the list of categories suggested in the book "Applying UML and Patterns: An Introduction to Object-Oriented Analysis and Design and Iterative Development".


### _Conceptual Class Category List_

**Business Transactions**

* Acquisition

---

**Transaction Line Items**

* Monetary unit

---

**Product/Service related to a Transaction or Transaction Line Item**

* Locomotive
* Station
* Station's Buildings 
* Railway Line

---

**Transaction Records**

* There are currently no items listed under this category

---  

**Roles of People or Organizations**

* Player
* Editor

---

**Places**

* Station
* City 
* Industry
* Map
* Scenario

---

**Noteworthy Events**

* There are currently no items listed under this category 

---

**Physical Objects**

* Resources
* Products

---

**Descriptions of Things**

* There are currently no items listed under this category

---

**Catalogs**

* List of Locomotives
* List of Carriages 
* List of Station's Buildings
* Railway Line's Catalog

---

**Containers**

* Station
* Train

---

**Elements of Containers**

* **Station:** type of Station's Buildings
* **Train:** locomotives and carriages available

---

**Organizations**

* Product Owner

---

**Other External/Collaborating Systems**

* There are currently no items listed under this category

---

**Records of finance, work, contracts, legal matters**

* There are currently no items listed under this category

---

**Financial Instruments**

* Budget
* Monetary Unit

---

**Documents mentioned/used to perform some work**

* There are currently no items listed under this category

---


## Rationale to identify associations between conceptual classes

An association is a relationship between instances of objects that indicates a relevant connection and that is worth of remembering, or it is derivable from the List of Common Associations:

- **_A_** is physically or logically part of **_B_**
- **_A_** is physically or logically contained in/on **_B_**
- **_A_** is a description for **_B_**
- **_A_** known/logged/recorded/reported/captured in **_B_**
- **_A_** uses or manages or owns **_B_**
- **_A_** is related with a transaction (item) of **_B_**
- etc.


| Concept (A) 	    	    |  Association   	  |           Concept (B) |
|-----------------------|:-----------------:|----------------------:|
| Editor                |      creates      |                   Map |
| Editor                |      selects      |                   Map |
| Editor                |      creates      |              Scenario |
| Editor                |      selects      |              Scenario |
| Editor                |       adds        |                  City |
| Editor                |       adds        |              Industry |
| Player                |       plays       |              Scenario |
| Player                |       plays       |             Simulator |
| Player                |       owns        |                 Train |
| Player                |       buys        |            Locomotive |
| Player                |      defines      |                 Route |
| Player                |      builds       |               Station |
| Player                |      selects      |               Station |
| Player                |      builds       |           RailwayLine |
| Map                   |     contains      |                  City |
| Map                   |     contains      |              Industry |
| Map                   |       uses        |              Scenario |
| Scenario              |     restricts     |            Locomotive |
| Scenario              |      defines      | HistoricalRestriction |
| Scenario              |     contains      |               Station |
| Scenario              |     restricts     |              Industry |
| Scenario              |       uses        |             Simulator |
| HistoricalRestriction |      affects      |               Element |
| HistoricalRestriction |      defines      |          ImportSupply |
| HistoricalRestriction |      defines      |          ExportDemand |
| Industry              |        is         |               Element |
| City                  |        is         |               Element |
| Element               |        has        |                Supply |
| Element               |        has        |                Demand |
| MixedIndustry         |        is         |              Industry |
| MixedIndustry         | imports / exports |                 Cargo |
| MixedIndustry         |        has        |                Supply |
| MixedIndustry         |        has        |                Demand |
| MixedIndustry         |        has        |          ImportSupply |
| MixedIndustry         |        has        |          ExportDemand |
| City                  |     contains      |            HouseBlock |
| Train                 |     contains      |            Locomotive |
| Train                 |     contains      |              Carriage |
| Train                 |    assigned to    |                 Route |
| Train                 |     stops at      |               Station |
| Train                 |   moves through   |           RailwayLine |
| Train                 |   moves through   |       ElectrifiedLine |
| Train                 |    transports     |                 Cargo |
| ElectricTrain         |        is         |                 Train |
| ElectricTrain         |     contains      |    ElectricLocomotive |
| ElectricTrain         |   moves through   |       ElectrifiedLine |
| ElectricLocomotive    |        is         |            Locomotive |
| ElectricLocomotive    |     requires      |       ElectrifiedLine |
| Carriage              |        has        |                 Cargo |
| Route                 |     contains      |               Station |
| Route                 |       uses        |           RailwayLine |
| Station               |      serves       |               Element |
| Station               | receives / stores |                 Cargo |
| StationType           |        is         |               Station |
| Station               |        has        |                Supply |
| Station               |        has        |                Demand |
| Station               |        has        |              Building |
| Station               |        is         |              Building |
| RailwayLine           |   connected to    |               Station |
| ElectrifiedLine       |        is         |           RailwayLine |
| Supply                |      defines      |                 Cargo |
| ImportSupply          |        is         |                Supply |
| Demand                |      defines      |                 Cargo |
| ExportDemand          |        is         |                Demand |

## Domain Model
Domain Model developed by our team:

![Domain Model](svg/project-domain-model.svg)