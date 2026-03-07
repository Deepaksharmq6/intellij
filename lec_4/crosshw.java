package lec_4;

public class crosshw {
    static void main(String[] args) {
    int n = 5;

    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= n; j++) {

            // Print * on both diagonals
            if (i == j || i + j == n + 1) {
                System.out.print("* ");
            } else {
                System.out.print("  ");
            }
        }
        System.out.println();
    }
}
}
