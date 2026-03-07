package lec_4;

import java.util.Scanner;

public class hollowrect {
        public static void main() {
            int rows = 5;      // number of rows
            int columns = 10;  // number of columns

            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= columns; j++) {

                    // Print star at borders
                    if (i == 1 || i == rows || j == 1 || j == columns) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
        }
    }
