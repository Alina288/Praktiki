public class Equation {

    public static double solve(double a) {
        double left = 1.0;
        double right = a;
        double eps = 1e-7;

        while (right - left > eps) {
            double mid = (left + right) / 2.0;
            double value = mid * mid - mid + Math.sqrt(mid);

            if (value < a) {
                left = mid;
            } else {
                right = mid;
            }
        }
        return (left + right) / 2.0;
    }
}