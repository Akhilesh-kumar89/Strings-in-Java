// Replace a character

// Replace all 'a' with '@' in a string.
package Level3LogicBuilding;

public class Replace_A_Character {
    public static void RplaceAcharacter(String s){
       String str= s.replace("H", "A");
       System.out.println(str);
    }
    public static void main(String[] args) {
        String s="Hello";
        RplaceAcharacter(s);
    }
}
