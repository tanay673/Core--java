public class Palindrome {
    public static boolean palidromeCheck(String str){
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString().equals(str);
    }

    public static String reverse(String str){
        return new StringBuffer(str).reverse().toString();
    }
    public static void main(String[] args) {
        System.out.println(palidromeCheck("madam"));

        System.out.println(reverse("tanay"));
    }
}
