package lec_4;

public class starplus {
    public static void main() {
        int n = 5;      // number of row// number of colum

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

                // Print star at borders
                if (i==((n+1)/2)||j==((n+1)/2)) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
