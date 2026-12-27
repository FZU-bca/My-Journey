import java.util.Scanner;

public class Bca26122601 {
    static public void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = "";
        String Ex = new String("AEIOUaeiou");
        do {
            a = sc.nextLine();
            if(a.equalsIgnoreCase("end")){
                break;
            }
            String[] a_set = a.split(" ");
            for(int i = 0; i < a_set.length; i++){
                int num = 0;
                for(int j = 0; j < a_set[i].length(); j++){
                    if(Ex.indexOf(a_set[i].charAt(j)) != -1){
                        num++;
                    }
                }
                System.out.print(num + " ");
            }
            System.out.println();
        } while(true);
        System.out.println("End");
        sc.close();
    }
}