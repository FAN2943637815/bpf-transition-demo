# Methodological correspondence

In transformed space let z be future observed flow and f the raw forecast. The public toy model uses prior z|s ~ N(a+b s,v) and likelihood f|z ~ N(c+d z,w). Gaussian conjugacy gives V=(1/v+d²/w)^(-1), M=V[(a+b s)/v+d(f-c)/w]. The code fixes a=.2, b=.97, v=.12², c=.1, d=1, w=.25². These are invented, not fitted research parameters.

ITS: s=log(Q0) at every horizon. ATS: s=log(Q0) at horizon 1, then s=M from the preceding update. exp(M) is the flow-space median, not its mean. The central 90% interval is exp(M ± 1.64485362695147 sqrt(V)). The log inverse avoids the finite-support issue of nonzero Box–Cox lambda, but does not reproduce the manuscript's fitted transformations.

These stages correspond conceptually to manuscript Section 3.2 (likelihood/prior, transition structures, posterior updating). They do not reproduce original parameter estimation, temporal grouping, zero-flow handling, distribution fitting, calibration or verification. The example has no observations at future horizons and reports no skill metrics. No multi-model or multi-dataset scientific validation is implied.
