# US31 - Revenue Analysis

## User Story

> As a Player, using the same data file as in the previous Sprint
(Sprint 2), I want to perform a statistical analysis to determine which
type of cargo contributes most significantly to the revenue of a given
station, in a specific year, both defined by the user. The goal for the
specified station/year is to identify the cargo (independent variable)
that shows the highest correlation with revenue (dependent variable).
Based on the selected cargo, a linear regression model should be ap
plied, presenting the error associated with the respective fit. Assuming
the amount of cargo increased by 10% in January of the following year,
estimate the expected revenue for January with a 95% confidence level.

---


## Acceptance Criteria

- **AC01:**  AC01: Programming Language: Python
- **AC02:**  AC02: Development environment: Jupyter Notebook
- **AC03:**  AC03: Work delivery format: A single Jupyter Notebook file, containing all the work carried out for all US.
- **AC04:**   AC04: Documented in Markdownformat, for each US,you must present:
1. Detailed description of the objectives and theoretical concepts on
which the answers were based.
2. Thorough analysis and interpretation of the obtained results, ex trapolated to the PI topic.
---


## Theoretical Introduction

Simple Linear Regression
Simple linear regression is a statistical method used to describe the relationship between one dependent variable (revenue, in our case) and a single independent variable (cargo quantity). It assumes that changes in the independent variable have a proportional, straight‑line effect on the expected value of the dependent variable
. The goal is to predict or explain how revenue varies as cargo levels change.

Pearson Correlation Coefficient (r)
The Pearson correlation coefficient quantifies the strength and direction of a linear relationship between two variables. Values range from –1 (perfect negative correlation) to +1 (perfect positive correlation), with 0 indicating no linear association
. In US31, it guides the selection of the cargo type most closely linked to revenue.

Method of Least Squares
To fit a regression line, the method of least squares finds the straight line that minimizes the overall squared distance between observed data points and the line itself. These squared distances are called residuals, and minimizing their sum ensures the best possible linear approximation to the data
. This procedure yields the regression intercept and slope entirely from the sample.

Coefficient of Determination (R²)
The coefficient of determination, often denoted R², measures the proportion of total variability in the dependent variable that is explained by the model. An R² close to 1 indicates the regression line captures most of the variation in revenue based on the chosen cargo, whereas an R² near 0 suggests little explanatory power

Confidence Intervals for the Mean Response
A confidence interval for the average revenue at a given cargo level expresses the range in which the true mean is expected to lie, with a chosen level of confidence (e.g., 95%). It accounts for both sampling variability and uncertainty in estimating model parameters.
.

Prediction Intervals for New Observations
A prediction interval quantifies the uncertainty when forecasting a single new revenue value at a specified cargo level. It is wider than the confidence interval for the mean, because it incorporates both the error in estimating the mean response and the natural variability of individual observations around that mean.




## Data Interpretation

1. Data Overview

- For Stuttgart in 2015, we have 12 monthly observations of cargo volumes (Iron, Coal, Steel, Vegetables, Cereals, Wool, Coffee, Cattle) and corresponding revenues.

- There are no missing values in any of the nine columns, ensuring our analyses use the full dataset.

2. Correlation Analysis

- Iron has the strongest positive linear association with revenue (r = 0.331), but the p‑value (≈ 0.29) indicates this correlation is not statistically significant at conventional thresholds (e.g. 0.05).

- Coal follows closely (r = 0.327, p ≈ 0.30), yet also lacks significance.

- Vegetables shows the strongest (but still non‑significant) negative association (r = –0.384, p ≈ 0.22).

- All other cargo types exhibit weaker correlations (|r| < 0.32) and high p‑values (p > 0.30), implying no clear linear link to revenue in this sample.

3. Regression Performance

- Using Iron as the predictor, the simple linear regression model yields an RMSE of 98.20.

- Given average monthly revenues around the 400–450 range, an RMSE near 100 indicates substantial prediction error—about ± 25% of typical revenues.

- The regression plot (Iron vs. Revenue) shows considerable scatter around the fitted line and a wide shaded band, reflecting high uncertainty.

4. Revenue Forecast for January

- Based on December 2015’s Iron volume (725.54) and a hypothetical 10% increase (to 798.09), the model forecasts January 2016 revenue as 413.58.

- The 95% confidence interval for the mean revenue at that Iron level spans [350.42, 476.75], indicating where the true average is likely to lie.

- The 95% prediction interval for an individual month’s revenue is much wider—[185.84, 641.32]—capturing both model uncertainty and natural monthly variability.

