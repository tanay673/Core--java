public class FindingDuplicates {

    public static String findDuplicates(String str){
        String res = "";
        for(int i = 0 ; i<str.length() ; i++){
            char ch = str.charAt(i);
            if(str.indexOf(ch,i+1) != -1 && !res.contains(String.valueOf(ch))){
                res+=str.charAt(i);
            }
            
        }

        return res;
    }
    public static void main(String[] args) {
        String res =findDuplicates("kitkat");
        System.out.println(res);
    }
}
