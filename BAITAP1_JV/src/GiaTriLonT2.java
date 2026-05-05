public class GiaTriLonT2 {
    public static void main(String[] args) {

        System.out.println(findSecondLargest(new int[]{1, 3, 4, 5, 0, 2})); // 4
        System.out.println(findSecondLargest(new int[]{10, 5, 10}));        // 5
        System.out.println(findSecondLargest(new int[]{3}));                // Integer.MIN_VALUE
    }
    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int max = arr[0];
        int second = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {
            // nếu tìm được số lớn hơn max
            if (arr[i] > max) {
                second = max;
                max = arr[i];
            }
            // nếu nhỏ hơn max nhưng lớn hơn second
            else if (arr[i] > second && arr[i] != max) {
                second = arr[i];
            }
        }

        return second;
    }
}
