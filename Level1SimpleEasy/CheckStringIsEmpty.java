// Check string is empty or not

// Given a string, check whether it is empty.
package Level1SimpleEasy;
public class CheckStringIsEmpty {
    public static void checkString(String s){
        int n=s.length();
        if(n==0){
            System.out.println("String is Empty:");
        }else{
            System.out.println("String is not Empty:");
        }
    }
    public static void main(String[] args) {
        String s="";
        checkString(s);
    }
    
}
