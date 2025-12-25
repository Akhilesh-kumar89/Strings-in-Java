// Count words

// Given a sentence "Java is easy", count the number of words.
package Level3LogicBuilding;

public class Count_words {
    public static void CountWords(String s){
        int count=0;
        for(int i=0; i<s.length();i++){
            count++;
        }
        System.out.println(count);
        System.err.println(count);
        
    }
    public static void main(String[] args) {
        String s= "This is a good boy";
        CountWords(s);
    }
    
}
