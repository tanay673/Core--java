
public class RemoveDuplicates {
    public static void main(String[] args) {
        String str = IO.readln();

        String viewd = "";
        String res = "";

        for (int i = 0; i < str.length(); i++) {
            String tempChar = ""+str.charAt(i);
            
            if(!viewd.contains(tempChar)){
                res+=tempChar;
                viewd+=tempChar;
            }
        }
        System.out.println(res);

    }
}
