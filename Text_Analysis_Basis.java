import java.util.Scanner;
import java.util.ArrayList;
import java.util.*;

public class Text_Analysis{
    public static boolean noWords(String s){
        if(s.equals("is") || s.equals("that") || s.equals("am")){
            return false;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        ArrayList <String> charText = new ArrayList<>();
        // Biến chữ thường hoa thành thường
        // Giải thuật tách từ;
        String words = "";
        for(char t : text.toCharArray()){
            if(t != ' '){
                words += t;
            }
            else {
                if(noWords(words)){
                    charText.add((String)words.toLowerCase());
                }
                words = "";
            }
        }
        if(!words.isEmpty()){
            if(noWords(words)){
                charText.add(words.toLowerCase());
            }
        }
        System.out.println(charText);
        sc.close();
    }
}