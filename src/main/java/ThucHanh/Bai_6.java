package ThucHanh;

import java.util.Scanner;

public class Bai_6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số nguyên dương n: ");
        int n = scanner.nextInt();

        String nhiPhan = "";
        int temp = n;

        while (temp > 0) {
            int du = temp % 2;
            nhiPhan = du + nhiPhan;
            temp = temp / 2;
        }

        System.out.println("Kết quả nhị phân: " + nhiPhan);

        scanner.close();
    }
}