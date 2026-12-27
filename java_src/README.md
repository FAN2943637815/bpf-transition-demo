# Central 90% interval and PUCI check

Run these commands from the repository root with JDK 17 or later.

```sh
javac -encoding UTF-8 -d build java_src/commonMath/PredictionInterval.java java_src/IntervalDemo.java
java -cp build IntervalDemo
```

The two files are independently written additions. They need no external libraries. The seven legacy utilities and the separate SupportDemo harness are described in [source scope](../docs/source_scope.md).

## What the example checks

The lower, median and upper probabilities are 0.05, 0.50 and 0.95. The central interval has nominal coverage 0.90. PredictionInterval derives the upper endpoint and nominal coverage from the same lower tail probability.

For the two-day example, discharge starts at 100 cubic meters per second. The transformed variable is the natural logarithm of discharge divided by 100, with the division inside the logarithm. Both the prior and likelihood have unit variance, unit slope and zero intercept. With synthetic transformed forecasts 0.40 and 0.60, posterior variance is 0.50. Day 2 uses the initial state 0 for ITS and the day-1 transformed median 0.20 for ATS.

| Synthetic forecast | 5th percentile | Median | 95th percentile |
|---|---:|---:|---:|
| Day 1, both structures | 38.2 | 122.1 | 390.8 |
| Day 2, ITS | 42.2 | 135.0 | 431.9 |
| Day 2, ATS | 46.6 | 149.2 | 477.4 |

All values in the table are synthetic discharges in cubic meters per second.

The interval score is `PUCI = (1 - abs(PCI - 0.90)) / ARIL`. PCI is the observed fraction falling inside the interval. ARIL is the mean of each interval width divided by its corresponding positive observed discharge. Both inputs are fractions. A higher score alone does not establish calibration. Inspect empirical coverage separately. See [Xiang et al. (2024), equations 10–12](https://doi.org/10.3390/w16131887).

These checks exercise the interval settings and scoring function. They do not regenerate any historical forecasts or establish the performance of either method at a real station.
