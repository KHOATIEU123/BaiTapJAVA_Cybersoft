import java.util.Scanner;

public class thuethunhapcanhan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập thu nhập cá nhân");
        double thunhap = sc.nextDouble();
        double  tax = 0;

        if (thunhap <= 5000) {
            tax = thunhap * 0.05;//5%
        } else if (thunhap <= 10000) {
            tax = thunhap * 0.10; //10%
        } else if (thunhap <= 18000) {
            tax = thunhap * 0.15;//15%
        } else if (thunhap <= 32000) {
            tax = thunhap* 0.20;//20%
        } else if (thunhap <= 52000) {
            tax = thunhap *0.25;//25%
        } else if (thunhap <= 80000) {
            tax = thunhap*0.30;//30%
        }else {
            tax = thunhap * 0.35;//35%
        }
        System.out.println("thuế phải trả " +tax);
    }
}
