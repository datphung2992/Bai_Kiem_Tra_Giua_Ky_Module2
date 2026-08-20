package ThucHanh;

import java.util.Scanner;

public class Bai_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập chiều cao h: ");
        int h = scanner.nextInt();

        for (int i = 0; i < h; i++) {

            for (int j = 0; j < h - 1 - i; j++) {
                System.out.print(" ");
            }

            for (int k = 0; k < 2 * i + 1; k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        scanner.close();
    }
}