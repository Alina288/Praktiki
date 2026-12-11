public class Binary {

    public static int findClosest(int[] a, int target) {
        int left = 0;
        int right = a.length - 1;

        while (right - left > 1) {
            int mid = (left + right) / 2;
            if (a[mid] < target) {
                left = mid;
            } else {
                right = mid;
            }
        }

        if (Math.abs(target - a[left]) <= Math.abs(a[right] - target)) {
            return a[left];
        } else {
            return a[right];
        }
    }
}
