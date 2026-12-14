import commonMath.CommonStatistics;
import commonMath.CommonProbability;
import commonMath.LeastSquaresFitMethod;
import commonTool.ArrayToVector;
import commonTool.VectorToArray;
import java.util.Arrays;

/** New public harness exercising selected original utilities on synthetic values. */
public class SupportDemo {
    private static void close(double actual, double expected) {
        if (Math.abs(actual - expected) > 1e-9) {
            throw new AssertionError(actual + " != " + expected);
        }
    }

    public static void main(String[] args) {
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {5, 8, 11, 14, 17};
        LeastSquaresFitMethod fit = new LeastSquaresFitMethod();
        close(fit.geta(x, y), 3);
        close(fit.getb(x, y), 2);
        close(CommonStatistics.getArithmeticMean(x), 3);
        close(CommonProbability.getCorrelationCoefficient(x, y), 1);
        double[] roundTrip = VectorToArray.getDoubleArr(ArrayToVector.convert(x));
        if (!Arrays.equals(x, roundTrip)) throw new AssertionError("Array conversion");
        System.out.println("Synthetic utility checks passed: slope=3, intercept=2, mean=3, r=1.");
        System.out.println("These checks do not validate manuscript forecasts.");
    }
}
