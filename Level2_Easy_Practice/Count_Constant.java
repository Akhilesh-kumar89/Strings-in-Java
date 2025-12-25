// Count consonants

// Given a string, count consonants (ignore spaces).
package Level2_Easy_Practice;

public class Count_Constant {
    public static void CountConstant(String s){
        int count =0;
        s=s.toLowerCase();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                if(ch !='a' && ch !='e' && ch !='i' && ch !='o' && ch !='u'){

                  count++;
                }
           }
        }
        System.out.println(" This string to  presrnt constant is :" + count);
    }
    public static void main(String[] args) {
        String s="hello";
        CountConstant(s);
    }
}
