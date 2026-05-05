public class dupli_demo {
    public static void main(String[] args) {

        System.out.println(RMduplicate("programming"));
        System.out.println(RMduplicate("acbcccd"));
    }

    public static String RMduplicate(String s) {

        String result = "";
        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);
            boolean isDuplicate = false;

            //kiem tra ki tu trong result

            for (int j = 0; j < result.length(); j++) {
                if (c == result.charAt(j)) {

                    isDuplicate = true;
                    break;

                }

            }
            if (isDuplicate == false) {
                result = result + c;
            }
        }


        return result;
    }
}