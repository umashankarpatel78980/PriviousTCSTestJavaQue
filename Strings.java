public class Strings {
    public static void palindrome(String str) {
        String str1 = str;
        String str2 = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            str2 = str2 + str.charAt(i);
        }
        if (str2.equals(str1)) {
            System.out.println("string is palindrom : " + str);
        } else {
            System.out.println("string is not palindrom " + str);
        }
    }

    public static void direction(String str) {
        int x = 0;
        int y = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'n')
                x = x + 1;
            else if (str.charAt(i) == 's')
                x = x - 1;
            else if (str.charAt(i) == 'e')
                y = y - 1;
            else
                y = y + 1;
        }
        int output = x * x + y * y;
        int result = (int) Math.sqrt(output);
        System.out.println(result);
    }

    public static void compress(String str) {
        StringBuffer str2 = new StringBuffer("");
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            str2.append(str.charAt(i));
            if (count > 1) {
                str2.append(Integer.toString(count));
            }
        }
        System.out.println(str2);
    }

    public static void main(String args[]) {
        String str = "racecar";
        palindrome(str);
        String str1 = "wneenesennn";
        direction(str1);
        String str2 = "aaabbcccdd";
        compress(str2);

    }
}
