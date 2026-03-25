package patterns;

public class Diamond {
    public static void main(String[] args) {
        int n = 5;
        diamond(n);
    }

    private static void diamond(int n) {
        for(int i = 1; i <= n; i++) {
            for(int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            for(int star = 1; star <= i; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
