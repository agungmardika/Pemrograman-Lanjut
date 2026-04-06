package pembelajaran;

import java.util.Scanner;

public class array2Dimensi {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] array2d = new int[2][3];
        System.out.println(array2d.length);
        System.out.println(array2d[0].length);
//        for (int i = 0; i < array2d.length; i++) {
//            for (int j = 0; j < array2d[i].length; j++) {
//                array2d[i][j] = input.nextInt();
//            }
//        }

        for (int i = 0; i < array2d.length; i++) {
            for (int j = 0; j < array2d[i].length; j++) {
                System.out.print(array2d[i][j]);
                System.out.print(" ");
            }
            System.out.println("");
        }

    }
}
