package lec_4;

public class vertically_flipped {
    static void main() {
        int n = 4;
        for(int i = 1; i<=n;i++){
            for(int j = 1 ;j<=n-i;j++){ // spaces
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){ // stars
                System.out.print("* ");
            }
            System.out.println();
        }


    }
}
