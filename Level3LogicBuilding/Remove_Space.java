// Remove spaces

// Given a string "J a v a", remove all spaces.
package Level3LogicBuilding;

public class Remove_Space {
    public static void RemoveSpace(String s){
        String str=s.replace(" " , "");
        System.out.println(str);
    }
    public static void main(String[] args) {
        String s="H e l l o";
        RemoveSpace(s);
    }
    
}
