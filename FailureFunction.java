public class FailureFunction {

    public static int[] computeFailureFunction(String pattern) {
        int n = pattern.length();
        int[] f = new int[n];

        int t = 0;
        f[0] = 0;

        for (int s = 1; s < n; s++) {

            while (t > 0 && pattern.charAt(t) != pattern.charAt(s)) {
                t = f[t - 1];
            }

            if (pattern.charAt(t) == pattern.charAt(s)) {
                t++;
            }

            f[s] = t;
        }

        return f;
    }

    public static void main(String[] args) {

        String[] testCases = {
                "abababaab",
                "aaaaaa",
                "abbaabb"
        };

        for (String pattern : testCases) {
            System.out.println("Pattern: " + pattern);
            int[] failure = computeFailureFunction(pattern);

            for (int value : failure) {
                System.out.print(value + " ");
            }
            System.out.println("\n");
        }
    }
}