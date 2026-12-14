# Selected original Java source

Seven supporting source files were selected from the author's `BPF_BC/src` project. They contain 909 source lines in total, including comments and blank lines. Original package names and author comments (including `JHG` attribution) are retained. Only text encoding and line endings were normalized to UTF-8/LF. The SHA-256 manifest records both original and public bytes; different hashes reflect this normalization. This selection does not establish authorship or licensing of legacy utilities beyond the retained notices.

| Public path | Function |
|---|---|
| java_src/commonMath/MathFunction.java | Odd/even helper used by median calculation |
| java_src/commonMath/CommonStatistics.java | Basic statistics |
| java_src/commonMath/CommonProbability.java | Empirical expectation, variance, covariance and correlation |
| java_src/commonMath/LeastSquaresFitMethod.java | Ordinary linear regression slope and intercept |
| java_src/commonTool/ArrayTool.java | Array calculations, frequency counting and deduplication |
| java_src/commonTool/ArrayToVector.java | Legacy array-to-Vector conversion |
| java_src/commonTool/VectorToArray.java | Legacy Vector-to-array conversion |

`SupportDemo.java` is a newly written harness, not original research code. It checks a known synthetic linear relationship, mean, correlation and an array conversion round trip. Legacy utilities assume well-formed nonempty input arrays; callers must check lengths, missing values, constant predictors and finite numbers. Their original behavior is preserved rather than silently repaired. Compilation can emit unchecked-operation warnings because the original implementation uses raw Vector types.

## Compile and run

From the repository root, using JDK 17 or later:

```sh
mkdir build
javac -encoding UTF-8 -d build java_src/commonTool/*.java java_src/commonMath/*.java java_src/SupportDemo.java
java -cp build SupportDemo
```

The original utilities require no third-party JARs. `build/` is ignored. This harness and the existing Python posterior demo are separate entry points.

## What remains withheld

`BPF_Parameter`, `BPF_Forecasted`, `Divide_Likelihood_Prior`, the `JiSuan*` experiment drivers, original Box-Cox calibration/search, meta-Gaussian model fitting, spreadsheet readers/writers, station-specific settings, model files and all private inputs remain outside this deposit. This is a deliberate partial source release. The utility harness does not reproduce posterior estimation, study preprocessing or manuscript evaluation.

The full conceptual chain is: paired calibration data → period grouping → transformation → likelihood regression and transition-dependent prior regression → posterior parameters → ITS/ATS forecast loop → inverse quantiles → verification against held-out observations. Public utilities illustrate numerical building blocks; `demo.py` illustrates only the posterior forecast loop with invented coefficients. No missing component is represented as implemented here.

## Reuse notices

The root MIT license applies to independently authored demonstration material. Selected legacy Java utilities are supplied for inspection with existing attribution preserved; no new blanket license is asserted for them. Their reuse requires checking rights with the relevant rights holders. This distinction does not affect public read access.
