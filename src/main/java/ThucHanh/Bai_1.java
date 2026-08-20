package ThucHanh;

import java.util.HashMap;
import java.util.Map;

public class Bai_1 {
    public static void main(String[] args) {
        int[] monDaBan = {3, 1, 3, 2, 1, 3};

        Map<Integer, Integer> demSoLan = new HashMap<>();

        for (int mon : monDaBan) {
            demSoLan.put(mon, demSoLan.getOrDefault(mon, 0) + 1);
        }

        int maxCount = 0;

        for (int soLan : demSoLan.values()) {
            if (soLan > maxCount) {
                maxCount = soLan;
            }
        }

        System.out.println("Số lần bán nhiều nhất: " + maxCount + " lần");
        System.out.print("Món bán chạy nhất: ");

        for (Map.Entry<Integer, Integer> entry : demSoLan.entrySet()) {
            if (entry.getValue() == maxCount) {
                System.out.print("Món " + entry.getKey() + " ");
            }
        }
    }
}
