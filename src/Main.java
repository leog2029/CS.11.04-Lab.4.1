import java.util.Scanner;

public class Main {

    // 1. parenthesesCheck
    public static boolean parenthesesCheck(String s) {
        int b = 0;
        for (int i =0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '('){
                b++;
            }else if(c == ')'){
                b--;
                if(b < 0){
                    return false;
                }
            }
        }
        return b == 0;
    }

    // 2. reverseInteger
    public static String reverseInteger(int n) {
        String digits = Integer.toString(Math.abs(n));
        String reversed = new StringBuilder(digits).reverse().toString();
        return n < 0 ? "-" + reversed : reversed;
    }


    // 3. encryptThis
    public static String encryptThis(String input) {
        if (input == null || input.isEmpty()){
            return "";
        }
        String[] words = input.split(" ");
        StringBuilder out = new StringBuilder();
        for(int i=0; i < words.length; i++){
            if(i > 0){
                out.append(" ");
            }
            out.append(encryptWord(words[i]));
        }
        return out.toString();
    }
    private static String encryptWord(String word){
        if(word.isEmpty()){
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((int) word.charAt(0));

        if(word.length() == 2){
            sb.append(word.charAt(1));
        } else if(word.length() > 2){
            char[] rest = word.substring(1).toCharArray();
            char temp = rest[0];
            rest[0] = rest[rest.length - 1];
            rest[rest.length-1] = temp;
            sb.append(rest);
        }
        return sb.toString();
    }


    // 4. decipherThis
    public static String decipherThis(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        String[] words = input.split(" ");
        StringBuilder out = new StringBuilder();
        for(int i=0; i < words.length; i++){
            if(i > 0){
                out.append(" ");
            }
            out.append(decipherWord(words[i]));
        }
        return out.toString();
    }
    private static String decipherWord(String word){
        if(word.isEmpty()){
            return "";
        }
        int idx = 0;
        while (idx < word.length() && Character.isDigit(word.charAt(idx))){
            idx++;
        }

        char first = (char) Integer.parseInt(word.substring(0, idx));
        StringBuilder sb = new StringBuilder();
        sb.append(first);

        String restStr = word.substring(idx);
        if(restStr.length() == 1){
            sb.append(restStr);
        }else if(restStr.length() >= 2){
            char[] rest = restStr.toCharArray();
            char temp = rest[0];
            rest[0] = rest[rest.length - 1];
            rest[rest.length - 1] = temp;
            sb.append(rest);
        }
        return sb.toString();
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println(parenthesesCheck("(())((()())())"));
        System.out.println(reverseInteger(1234));
        System.out.println(encryptThis("Hello good day"));
        System.out.println(decipherThis("72olle 103doo 100ya"));
        scanner.close();
    }
}

