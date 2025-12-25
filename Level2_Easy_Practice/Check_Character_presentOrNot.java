// Check character present or not

// Given a string and a character, check whether that character exists in the string.
package Level2_Easy_Practice;

public class Check_Character_presentOrNot {
    public static void CheckCharacter(String s , char ch){
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)==ch){
                System.out.println("Yes, Your Key is Present");
            }
        }
    }
    public static void main(String[] args) {
        String s= "hello";
        char ch='e';
        CheckCharacter(s,ch);
    }
    
}
