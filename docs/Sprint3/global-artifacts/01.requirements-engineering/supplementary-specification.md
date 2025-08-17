# Supplementary Specification (FURPS+)

## Functionality

_Specifies functionalities that:  
&nbsp; &nbsp; (i) are common across several US/UC;  
&nbsp; &nbsp; (ii) are not related to US/UC, namely: Audit, Reporting and Security._

### Security

1. All those who wish to use the application must be authenticated with
a password of seven alphanumeric characters, including three capital
letters and two digits.

## Usability

_Evaluates the user interface. It has several subcategories,
among them: error prevention; interface aesthetics and design; help and
documentation; consistency and standards._

## Reliability

_Refers to the integrity, compliance and interoperability of the software. The requirements to be considered are: frequency and severity of failure, possibility of recovery, possibility of prediction, accuracy, average time between failures._

## Performance

_Evaluates the performance requirements of the software, namely: response time, start-up time, recovery time, memory consumption, CPU usage, load capacity and application availability._

## Supportability

_The supportability requirements gathers several characteristics, such as:
testability, adaptability, maintainability, compatibility,
configurability, installability, scalability and more._

### Testability:

1. The development team must implement unit tests for all methods, except
   for the methods that implement Input/Output operations. Unit
   tests should be implemented using the JUnit 5 framework.


## +

### Design Constraints

_Specifies or constraints the system design process. Examples may include: programming languages, software process, mandatory standards/patterns, use of development tools, class library, etc._

1. Validation of business rules must be respected when recording and updating
   data.<br><br>

2. The class structure must be designed to allow easy maintenance and
   the addition of new features, following the best Object-Oriented (OO)
   practices.<br><br>

3. The application must be developed in Java language.<br><br>

4. The application documentation must be in English.<br><br>

5. During system development, the team must:<br><br>

   * adopt best practices for identifying requirements and for OO software analysis and design.<br><br>
   * adopt recognized coding standards (e.g., CamelCase).<br><br>

6. The JaCoCo plugin should be used to generate the coverage report.<br><br>

7. All the images/figures produced during the software development process should be recorded in SVG format.<br><br>

8. The application ought to employ object serialization to guarantee the
   persistence of the data in two successive runs.


### Implementation Constraints

_Specifies or constraints the code or construction of a system such
such as: mandatory standards/patterns, implementation languages,
database integrity, resource limits, operating system._

1. During system development, the team must:<br><br>
   * use Javadoc to generate useful documentation for Java code.<br><br>

### Interface Constraints

_Specifies or constraints the features inherent to the interaction of the
system being developed with other external systems._

### Physical Constraints

_Specifies a limitation or physical requirement regarding the hardware used to house the system, as for example: material, shape, size or weight._