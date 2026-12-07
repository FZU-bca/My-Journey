import java.util.Scanner;
public class Bca26120703 {
    static public void main(String[] args){
        Scanner sc=new Scanner(System.in);
        boolean bool=true;
        int num_1=0;
        num_1=sc.nextInt();
        int i=0;
        while(bool==true){
            if(Math.pow(i-1,2)<num_1&&num_1<Math.pow(i+1,2)){
                System.out.println(i);
                bool=false;
            }
        i++;
        }
    }
}
