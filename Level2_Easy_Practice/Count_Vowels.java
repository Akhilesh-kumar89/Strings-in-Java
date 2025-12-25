// Count vowels

// Given a string, count how many vowels (a, e, i, o, u) are present.
package Level2_Easy_Practice;

public class Count_Vowels {
    public static void CountVowels(String s){
        int count =0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u' || s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='I' || s.charAt(i)=='O' || s.charAt(i)=='U'){
                count++;

            }

        }
        System.out.println("This String , Vowels Present : " +count);
    }
    public static void main(String[] args) {
        String s= "Ram is a good boy";
        CountVowels(s);
    }
    
}
