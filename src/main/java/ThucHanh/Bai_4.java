package ThucHanh;

import java.util.Scanner;

public class Bai_4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tử số a: ");
        int a = scanner.nextInt();

        System.out.print("Nhập mẫu số b: ");
        int b = scanner.nextInt();

        int ucln = timUCLN(a, b);

        int tuSoToiGian = a / ucln;
        int mauSoToiGian = b / ucln;

        System.out.println(
                "Phân số tối giản: " + tuSoToiGian + "/" + mauSoToiGian
        );

        scanner.close();
    }

    public static int timUCLN(int x, int y) {
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        return Math.abs(x);
    }
}