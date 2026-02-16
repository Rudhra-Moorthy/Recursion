package easy;

public class CountStepsToReduce {

    public static void main(String[] args) {
        int n = 8;
        System.out.println("No. of Steps required to reduce " + n + " to 0: " + numberOfSteps(n));
    }

    private static int numberOfSteps(int n) {
        return helper(n, 0);
    }

    static int helper(int n, int count) {
        if(n == 0) {
            return count;
        }

        if(n % 2 == 0) {
            return helper(n / 2, ++count);
        }
        return helper(n - 1, ++count);
    }

}
