// Find duplicate characters

// Given a string, print duplicate characters.
package Level3LogicBuilding;

public class Find_Duplicate_Character {
    public static void FindDuplicateCharacter(String s){
        s=s.toLowerCase();
        for(int i=0; i<s.length(); i++){
            for(int j=i+1; j<s.length(); j++){
                if(s.charAt(i)==s.charAt(j)){
                    System.out.println(s.charAt(i));
                }
            }

        }
    }
    public static void main(String[] args) {
        String s= "Hhelloo";
        FindDuplicateCharacter(s);
    }
    
}
