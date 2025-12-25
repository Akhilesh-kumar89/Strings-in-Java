// Convert to uppercase

// Given a string "java", convert it to "JAVA".
package Level2_Easy_Practice;

public class Convert_TO_UpperCase {
    public static void ConverUpperCase(String s){
        s=s.toUpperCase();
        
        System.out.println(s);
    }

    public static void main(String[] args) {
        String s="Good morning every one, good morning sir for giving me this chance to introduce my self";
        ConverUpperCase(s);
    }
}
