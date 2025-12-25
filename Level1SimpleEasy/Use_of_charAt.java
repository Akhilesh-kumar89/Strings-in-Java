//import java.util.*;
package Level1SimpleEasy;
public class Use_of_charAt {
    public static void StringCount(String s){
        int count=0;
     
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='A' || s.charAt(i)=='a'){
                count++;
            }
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        String s="Mohan is a Good Boy";
        StringCount(s);
    }
    
}
