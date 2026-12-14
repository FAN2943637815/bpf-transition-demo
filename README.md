# Bayesian streamflow postprocessing: transition-structure demonstration

Companion demonstration for **Effects of Transition Structures on Bayesian Postprocessing of Multi-Lead-Time Streamflow Forecasts** (Xie et al., manuscript under revision).

## Scope and availability

This repository explains the computational logic of interval-transition (ITS) and adjacent-transition (ATS) Bayesian postprocessing at lead times of 1–10 days. It is an independently written educational implementation, not the original Java research software. All included inputs are synthetic. No original source code, station observations, ECMWF–SWAT hindcasts, calibrated parameters, SWAT projects, or manuscript numerical results are distributed.

**This repository cannot reproduce or authenticate the manuscript tables and figures.** It provides public access to a limited methodological demonstration, not a complete open-data deposit. Journal acceptance of this disclosure must be determined by the editor.

## Run

Python 3.10+; standard library only; no installation or external data required.

```sh
python demo.py
```

The command generates `data/synthetic.csv` and `outputs/posterior.csv`. Repeated runs are deterministic. The example uses a log transform (the lambda=0 special case of Box–Cox), invented Gaussian coefficients and one synthetic forecast origin. The values have nominal units of m³/s and represent no real station or date. They are not ECMWF or SWAT outputs.

## Workflow

1. Read a positive initial flow and positive raw forecasts.
2. Transform flows into log space.
3. Construct a Gaussian state-dependent prior.
4. Combine it with a Gaussian forecast likelihood using Bayes' theorem.
5. Invert posterior 5th, 50th and 95th percentiles.
6. ITS retains the initial state; ATS uses the previous posterior median as the next state.

Both structures share the same invented likelihood. The toy prior coefficients also coincide; the distinction is solely the conditioning state. ATS propagates a point estimate, not the full posterior distribution. Neither structure is guaranteed to perform better.

## Files

| File | Purpose |
|---|---|
| `demo.py` | Runnable transparent toy workflow |
| `data/synthetic.csv` | Generated illustrative inputs |
| `docs/methodology.md` | Equations, assumptions and correspondence |
| `docs/availability.md` | Deposit inventory and unresolved reviewer requests |

The manuscript reports six upper Yangtze stations, a Bayesian calibration period of 2008–2016 and evaluation period of 2017–2019. None of those records is represented by this example. Original implementation includes Box–Cox and other transformation branches, period grouping, parameter estimation and spreadsheet interfaces; these are outside this public demo.

## Citation and reuse

Cite the manuscript title and authors as listed in the eventual published article, and cite this repository URL with a commit identifier. No article DOI or archival DOI is asserted. Original demonstration code is provided under the MIT license; synthetic data are released under CC0 1.0 (https://creativecommons.org/publicdomain/zero/1.0/).

Repository organization was informed by the public [reservoir demonstration example](https://github.com/FAN2943637815/endogenous-reservoir-storage-demo); no implementation was copied.
