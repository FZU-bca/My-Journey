import java.util.Scanner;
public class Bca26122701 {
    static public void main(String[] args){
       Scanner sc = new Scanner(System.in);
       String in = new String("");
       in = sc.nextLine();
       int[] count = {26};
       for(int  i = 0 ; i<in.length() ; i++){
           count[in.charAt(i)-'a']++;
       }
       for(int j = 0 ; j<in.length() ; j++){
           if(count[in.charAt(j)]!=0){
               System.out.println(in.charAt(j)+" "+count[j]);
           }
       }
    }
}
