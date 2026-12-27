import java.util.Scanner;
public class Bca26122602 {
    static public void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int[] num_set = new int[num];
    for(int n = 0 ; n < num ; n++){
        num_set[n] = sc.nextInt();
    }
    double sum = 0;
    double ave = 0;
    for(int i = 0 ; i < num_set.length ; i ++){
        sum+=num_set[i];
    }
    ave = sum / num;
    int[] count = new int [100];
    for(int j = 0 ; j < num_set.length ; j++){
        count[num_set[j]-1]++;
    }
    System.out.println(num + "" + ave);
    for(int i2 = 0 ; i2 < num_set.length ; i2++){
        if(count[num_set[i2]-1]!=0){
            System.out.println(num_set[i2]+" "+count[num_set[i2]-1]);
            count[num_set[i2]-1]=0;
        }


    }

    }
}
