// the non static blocks and non static fields are placed after super() in constructor
// non static block / fields are executed in the order they are written in. 
class Test{

   static {  
        x =100;
        System.out.println(Test.x);
        System.out.println(x);
    }

    static int x;

}

public class NSB {

    public static void main(String[] args) {
        Test test = new Test();
        
    }
}