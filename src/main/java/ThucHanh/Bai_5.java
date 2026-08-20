package ThucHanh;

public class Bai_5 {

    public static void main(String[] args) {
        int[] arr = {1, 4, 7, 9, 12};
        int x = 9;

        int left = 0;
        int right = arr.length - 1;
        int viTri = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == x) {
                viTri = mid + 1;
                break;
            }
            if (arr[mid] < x) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        if (viTri != -1) {
            System.out.println("Vị trí " + viTri);
        } else {
            System.out.println("Không tìm thấy");
        }
    }
}