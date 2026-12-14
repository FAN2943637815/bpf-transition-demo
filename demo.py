"""Independent synthetic teaching example; never reproduces manuscript results."""
import csv
import math
from pathlib import Path
from statistics import NormalDist

ROOT = Path(__file__).resolve().parent


def update(state, forecast):
    """Prior z~N(.2+.97*state,.12²); forecast|z~N(.1+z,.25²)."""
    prior_mean = .2 + .97 * state
    prior_variance, noise_variance = .12**2, .25**2
    variance = 1 / (1 / prior_variance + 1 / noise_variance)
    mean = variance * (prior_mean / prior_variance + (forecast - .1) / noise_variance)
    return mean, variance


def main():
    initial = 1000.0
    raw = [initial * math.exp(.025 * k + .08 * math.sin(k)) for k in range(1, 11)]
    (ROOT / 'data').mkdir(exist_ok=True)
    with (ROOT / 'data/synthetic.csv').open('w', newline='', encoding='utf-8') as f:
        writer = csv.writer(f)
        writer.writerow(['lead_day', 'initial_flow_m3s', 'raw_synthetic_flow_m3s'])
        writer.writerows((k, initial, q) for k, q in enumerate(raw, 1))
    rows = []
    for structure in ('ITS', 'ATS'):
        state = math.log(initial)
        for k, q in enumerate(raw, 1):
            mean, variance = update(state, math.log(q))
            quantiles = [math.exp(mean + math.sqrt(variance) * NormalDist().inv_cdf(p))
                         for p in (.05, .5, .95)]
            rows.append([structure, k, math.exp(state), *quantiles])
            if structure == 'ATS':
                state = mean
    (ROOT / 'outputs').mkdir(exist_ok=True)
    with (ROOT / 'outputs/posterior.csv').open('w', newline='', encoding='utf-8') as f:
        writer = csv.writer(f)
        writer.writerow(['structure', 'lead_day', 'conditioning_flow_m3s',
                         'q05_m3s', 'q50_m3s', 'q95_m3s'])
        writer.writerows(rows)
    print('Synthetic demonstration only: outputs/posterior.csv')


if __name__ == '__main__':
    main()
