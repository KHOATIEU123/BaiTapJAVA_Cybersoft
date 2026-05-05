public class Tongcacsocosan {
    public static void main(String[] args) {
        System.out.println(sum(10)); // 30
        System.out.println(sum(5));  // 6
    }public static int sum(int n) {
        int sum = 0;

        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                sum = sum + i;
            }
        }

        return sum;
    }
}
