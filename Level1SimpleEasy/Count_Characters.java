// Count characters

// Given a string "Hello", print how many characters it has.
package Level1SimpleEasy;
public class Count_Characters {
    public static void CountChracters(String s){
        int count=0;
        for(int i=0; i<s.length();i++){
            count++;
        }
        System.out.println("Your String Length is :"+count);
    }
    public static void main(String[] args) {
        String s="Hello World!";
        CountChracters(s);
    }
    
}
