public class Prefix {
    private static int[] pref;

    public static void prefixSums(int[] a) {
        pref = new int[a.length + 1];
        for (int i = 0; i < a.length; i++) {
            pref[i + 1] = pref[i] + a[i];
        }
    }

    public static int getSum(int i, int j) {
        return pref[j + 1] - pref[i];
    }
}