package commonMath;

/**
 * Central 90% prediction interval and its dimensionless efficiency score.
 * The probabilities are fractions. Both tails have probability 0.05.
 */
public final class PredictionInterval {
    private PredictionInterval() {}

    public static final double LOWER = 0.05;
    public static final double MEDIAN = 0.50;
    public static final double UPPER = 1.0 - LOWER;
    public static final double NOMINAL_COVERAGE = 1.0 - 2.0 * LOWER;

    /**
     * @param coverage observed fraction inside the prediction interval (PCI)
     * @param meanRelativeWidth average interval width divided case by case
     *                          by positive observed discharge (ARIL)
     * @return PUCI, using nominal coverage as the reference
     */
    public static double puci(double coverage, double meanRelativeWidth) {
        if (!(coverage >= 0.0 && coverage <= 1.0)) {
            throw new IllegalArgumentException("PCI must be a fraction from 0 to 1.");
        }
        if (!Double.isFinite(meanRelativeWidth) || meanRelativeWidth <= 0.0) {
            throw new IllegalArgumentException("ARIL must be finite and positive.");
        }
        return (1.0 - Math.abs(coverage - NOMINAL_COVERAGE)) / meanRelativeWidth;
    }
}
