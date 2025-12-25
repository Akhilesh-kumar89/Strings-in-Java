// Palindrome check

// Given a string "madam", check whether it is a palindrome.
package Level3LogicBuilding;
public class Palindrome_Check {
    public static void PalindromeCheck(String s){
        int n=s.length();
        for(int i=0; i<s.length();i++){
            if(s.charAt(i) != s.charAt(n-1-i)){
                System.out.println("It's is not Palindrome String");

            }
        }
        System.out.println("it's is Palindrome String");
    }
    public static void main(String[] args) {
        String s="madam";
        PalindromeCheck(s);
    }


    
}
