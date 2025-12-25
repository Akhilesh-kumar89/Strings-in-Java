// Count a specific character

// Given a string "Akhilesh", count how many times 'A' appears.
package Level1SimpleEasy;
public class Count_Aspecific_Character {
    public static void CountASpecificCharacter(String s){
       int count =0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='A'){
                count++;
            }
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        String s="Ratan KumAr";
        CountASpecificCharacter(s);
    }
}
