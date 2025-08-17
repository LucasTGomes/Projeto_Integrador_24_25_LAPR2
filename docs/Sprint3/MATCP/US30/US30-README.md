# US30 – Best Fitting-Curve

## User Story

> As a Product Owner, I want to obtain the best-fitting curve for the previous sample, and see it graphically.


---


## Acceptance Criteria

- **AC01:** The fitted curve should align with the reference function obtained from the theoretical analysis of the procedure’s complexity.

---


## Theoretical Introduction

User Story US30 requires presenting the asymptotic behavior of execution running times for two core railway network algorithms—connectivity and Eulerian path—as a function of input size. According to AC01, the fitted curve must align with the algorithm’s theoretical complexity class. We employ polynomial regression of a predetermined degree (informed by US26) to capture both the shape and growth rate of the data. Specifically:

- US13 – Connectivity: O(n⁴).

- US14 – Eulerian Path: O(n³). 

Polynomial regression finds coefficients that minimize the sum of squared errors between observed and predicted values, ensuring the fitted curve reflects both the algorithmic theory and measured performance.

## Data Interpretation

- The polynomial degrees were determined from the US26 analysis:

US13 – Connectivity: degree 4

US14 – Eulerian Path: degree 3

- Visual Observations and Model Choice

US13 – Connectivity

Applied a 4th-degree polynomial regression to best fit the steep, accelerating trend in the scatter plot. Lower-degree models (linear, quadratic) failed to capture the curvature.

Linear regression was not used because data clearly deviated from any straight-line trend.

US14 – Eulerian Path

Applied a 3rd-degree polynomial regression to model mild non-linearities. A cubic fit balanced flexibility and stability better than a simple linear model.

Linear regression was not used, as it underfits the observed curvature.

- Best Fit Summary

US13 data exhibited strong non-linear growth; the 4th-degree model achieved the closest alignment.

US14 data followed a near-linear pattern with some curvature; the 3rd-degree model provided the best fidelity.

By selecting polynomial degrees grounded in theoretical complexity and empirical shape, we fully satisfy AC01: the fitted curves represent each algorithm’s performance both theoretically and empirically.

