import java.util.Scanner;

public class SumDiagonals {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the shape of this matrix");
        int n = sc.nextInt();
        int[][] mar = new int [n][n];
        int sum1 = 0;
        int sum2 = 0;
        int[] sel = new int [n*n];
        System.out.println("please enter the number in this matrix");
        for(int a = 0 ; a < n ; a++){
            for(int b = 0 ; b < n ; b++){
                System.out.println("please full the matrix");
                mar[a][b]=sc.nextInt();
                sel[a*n+b] = mar[a][b];
            }

        }


        for(int i =0 ; i < n ; i++){
            int num = mar[i][i];
            sum1 += num;
        }
        for(int j = 0 ; j < n ; j++){
            int num = mar[n-1-j][n-1-j];
            sum2 += num;
        }
        System.out.println(n);
        for(int c = 0; c< n*n ; c++){
            System.out.print(sel[c]+" ");
        }
        System.out.println();
        System.out.println("Sum of diagonal1= "+sum1);
        System.out.println("Sum of diagonal2= "+sum2);
        System.out.println(sum1+sum2);




    }


}
