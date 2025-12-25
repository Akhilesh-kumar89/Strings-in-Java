// Print each character

// Given a string "Java", print each character on a new line.
package Level1SimpleEasy;
public class Print_each_CharacterNewLine {
    public static void PrintEachCharacter(String s){
        for(int i=0; i<s.length();i++){
           
            System.out.println(s.charAt(i));
        }
    }
    public static void main(String[] args) {
        String s="Hello";
        PrintEachCharacter(s);
    }
}
