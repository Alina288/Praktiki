public class diplom {

    public static long minSquareSide(long n, long w, long h) {
        long left = 0;
        long right = Math.max(w, h) * n;
        while (right - left > 1) {
            long mid = left + (right - left) / 2;

            if (canFit(mid, n, w, h)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }
    private static boolean canFit(long side, long n, long w, long h) {
        long cols = side / w;
        long rows = side / h;

        if (cols == 0 || rows == 0) {
            return false;
        }

        if (cols >= n || rows >= n) {
            return true;
        }
        return cols * rows >= n;
    }
}