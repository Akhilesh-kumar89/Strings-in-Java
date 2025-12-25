// First and last character

// Given a string, print the first and last character.
package Level1SimpleEasy;
public class FindThe_FirstAnd_Last_Character {
    public static void FirstAndLastCharacter(String s){
       char firstChar=s.charAt(0);
       char lastChar=s.charAt(s.length()-1);
       System.out.println("First Character :" + firstChar);
       System.out.println("Last Character :" + lastChar);
    }
    public static void main(String[] args) {
        String s="Hello";
        FirstAndLastCharacter(s);
    }
}
