// Reverse a string

// Given a string "hello", print "olleh".
package Level2_Easy_Practice;

public class Reverse_OfA_String {
    public static void ReverseOgAString(String s){
        for(int i=s.length()-1; i>=0; i--){
          
            System.out.print(s.charAt(i));
        }
    }
    public static void main(String[] args) {
       String s="Hello";
       ReverseOgAString(s); 
    }
    
}
