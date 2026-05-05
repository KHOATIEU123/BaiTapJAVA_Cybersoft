public class chuoidoixung { //chuooix đối xứng là chuỗi có chữ kí tự đầu và cuooisd giống nhau kể cả khi đảo ngược

    public static void main(String[] args) {
        System.out.println(Palindrome("madam"));//true
        System.out.println(Palindrome("hello"));//false


    }
    public  static boolean Palindrome(String P){
        int top =0;
        int bot = P.length() -1;//index bằng 4 , ngoaif đời thì đếm bằng 12345
        while (top<bot){

            if (P.charAt(top) != P.charAt(bot)){
                return false;
            }
           top ++;
            bot--;
            //hai bên “ép vào giữa”


        }return  true;
    }

}
