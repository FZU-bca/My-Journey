import java.util.Scanner;

public class HistogramPrinter {
    static public void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String n = new String("");
        n = sc.nextLine();
        char[] data =n.toCharArray();
        System.out.println("Please enter the data");
        char[] cha ={'0','1','2','3','4','5','6','7','8','9'};
        int[] count ={0,0,0,0,0,0,0,0,0,0};
        for(int i = 0 ; i < n.length() ; i++){
            for(int j = 0; j < cha.length ; j++){
                if(data[i]==cha[j]){
                    count[j]++;
                }
            }
        }

        int max = 0;
        int index_max_num = 0;
        for( int a = 0; a< count.length ; a++){
            if(count[a]>=max){
                max=count[a];
                index_max_num=a;
            }
        }
        for(int a = max; a >0; a--){
            for(int b = 0; b < count.length ; b++){
                if(a>count[b]){
                    System.out.print("   ");
                }
                else{
                    System.out.print("["+b+"]");
                }

            }
            System.out.println();


        }
    }
}
