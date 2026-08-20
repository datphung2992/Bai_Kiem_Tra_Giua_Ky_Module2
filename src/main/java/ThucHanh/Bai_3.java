package ThucHanh;

import java.util.Scanner;

public class Bai_3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập một câu: ");
        String input = scanner.nextLine();

        String[] dsTu = input.trim().split("\\s+");

        int soTu = dsTu.length;
        String tuDaiNhat = "";

        for (String tu : dsTu) {
            if (tu.length() > tuDaiNhat.length()) {
                tuDaiNhat = tu;
            }
        }

        System.out.println("Số từ: " + soTu);
        System.out.println("Từ dài nhất: " + tuDaiNhat);

        scanner.close();
    }
}