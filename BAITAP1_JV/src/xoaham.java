public class xoaham {
    public static void main(String[] args) {
        System.out.println(remove("Cybersoft")); // Cbrsft
        System.out.println(remove("hello"));     // hll
    }

    public static String remove(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u' &&
                    c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U') {


                result = result + c;
            }
        }

        return result;
    }
}