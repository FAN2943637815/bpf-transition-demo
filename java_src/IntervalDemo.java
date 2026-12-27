import commonMath.PredictionInterval;
import java.util.Locale;

/** Self-contained checks using invented inputs only. Run with JDK 17 or later. */
public final class IntervalDemo {
    private static final double Z95 = 1.6448536269514722;

    private static void check(double actual, double expected) {
        if (!Double.isFinite(actual) || Math.abs(actual - expected) > 1e-8) {
            throw new AssertionError("Got " + actual + ", expected " + expected);
        }
    }

    private static void show(String label, double mean, double expectedLow,
                             double expectedMedian, double expectedHigh) {
        // Centered natural log of Q/100, with posterior variance 1/2.
        double halfWidth = Z95 * Math.sqrt(0.5);
        double lower = 100.0 * Math.exp(mean - halfWidth);
        double median = 100.0 * Math.exp(mean);
        double upper = 100.0 * Math.exp(mean + halfWidth);
        check(lower, expectedLow);
        check(median, expectedMedian);
        check(upper, expectedHigh);
        System.out.printf(Locale.ROOT, "%s  %.1f  %.1f  %.1f%n", label, lower, median, upper);
    }

    public static void main(String[] args) {
        check(PredictionInterval.LOWER, 0.05);
        check(PredictionInterval.MEDIAN, 0.50);
        check(PredictionInterval.UPPER, 0.95);
        check(PredictionInterval.NOMINAL_COVERAGE, 0.90);
        check(PredictionInterval.UPPER - PredictionInterval.LOWER,
              PredictionInterval.NOMINAL_COVERAGE);

        // Prior and likelihood each have unit variance and unit slope.
        double initial = 0.0;
        double day1 = (initial + 0.40) / 2.0;
        double day2ITS = (initial + 0.60) / 2.0;
        double day2ATS = (day1 + 0.60) / 2.0;
        System.out.println("Synthetic discharge in m^3/s: 5th, 50th, 95th percentiles");
        show("Day 1 both", day1, 38.1712659502, 122.1402758160, 390.8240034762);
        show("Day 2 ITS ", day2ITS, 42.1857730343, 134.9858807576, 431.9273227278);
        show("Day 2 ATS ", day2ATS, 46.6224895140, 149.1824697641, 477.3535158009);

        // At fixed width, a five-point miss on either side gets the same penalty.
        check(PredictionInterval.puci(0.90, 0.50), 2.0);
        check(PredictionInterval.puci(0.85, 0.50), 1.9);
        check(PredictionInterval.puci(0.95, 0.50), 1.9);
        for (double[] pair : new double[][] {{90, 0.5}, {-1, 0.5}, {Double.NaN, 0.5},
                                             {0.9, 0}, {0.9, Double.POSITIVE_INFINITY}}) {
            try {
                PredictionInterval.puci(pair[0], pair[1]);
                throw new AssertionError("Invalid input accepted");
            } catch (IllegalArgumentException expected) {
                // Invalid fractions and widths must be rejected.
            }
        }
        System.out.println("Central interval and PUCI checks passed.");
    }
}
