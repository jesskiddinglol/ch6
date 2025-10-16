
import java.util.Scanner;

public class ch6 {
    
    public static void main (String[]args) {
    Scanner in = new Scanner (System.in);
    String input = in.nextLine();
    //int n = in.nextInt();
    System.out.println(pigLatinSentence(input));
    //System.out.println(convertToBinary(n));
    //System.out.println(ppap(input));
    //System.out.println(palindrome(input));
    }
    
    public static String convertToBinary(int num) {
        String keep = "";
        while(num > 0) {
           int remainder = num%2;
            keep = keep + remainder;
            num = num/2;
        }
        String pop = "";
        for( int i = keep.length(); i > 0; i --) {
            pop = pop + keep.substring(i-1, i);
        }
        return pop;
    }
    
    public static String pigLatin(String msg) {
        String add = "ay";
        String emp = "";
        String start = msg.substring(0, 1);
        if(msg.length () <= 2) {
            emp = emp + msg.substring(0, msg.length());
        }
        if(msg.length() > 2) {
        emp = emp + msg.substring(1, msg.length())+ start+ add;
        }
        return emp;
    }
    
    public static String pigLatinSentence(String sentence) {
        String newSentence = "";
        while(sentence.indexOf(" ") >=0) {
            int spaceIndex = sentence.indexOf(" ");
            String word = sentence.substring(0, spaceIndex);
            newSentence = newSentence + pigLatin(word) + " ";
            sentence = sentence.substring(spaceIndex+1);
        }
        
        newSentence = newSentence + pigLatin(sentence);
        
        
        return newSentence;
    }
    
    public static String ppap (String str) {
   
     
    int first = str.indexOf(",", 7);
    int second = str.lastIndexOf(" ", str.length());

    String capital = str.substring(second+1, second+2);
    
       String after = str.substring(8, first);
       String before = str.substring(second+2, str.length()-1);
       String newString =  "Uh! " + capital.toUpperCase() + before + after + ".";
    
   
    return newString; 
}
    public static boolean palindrome(String str) {
        String forward = "";
        String backwards = "";
        String nonLetters = ",.:;(){}!@#$%^&*? ";
    
        
        for(int i = 0; i < str.length(); i ++) {
            if(!nonLetters.contains(str.substring(i, i+1))) {
            String a = str.substring(i, i + 1);
            forward = forward + a;
        }
        }
        
        for(int i = str.length(); i > 0; i --) {
            if(!nonLetters.contains(str.substring(i-1, i))) {
            String b = str.substring(i-1, i);
            backwards = backwards + b;
        }
        }
        System.out.println(forward);
        System.out.println(backwards);
        if(backwards.toLowerCase().equals(forward.toLowerCase())) {
            return true;
        } else {
            return false;
        }
    }
}