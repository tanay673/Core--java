import java.util.Arrays;

public class SortingString {
    public static String sortString(String str){
         char [] ch = str.toCharArray();
         Arrays.sort(ch);
         return new String(ch);
    }
    public static void main(String[] args) {
        System.out.println(sortString("zxy"));
    }
}