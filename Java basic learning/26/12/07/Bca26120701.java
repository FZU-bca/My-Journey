import java.util.Scanner;

public class Bca26120701 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Please enter a non-negative number:");
            String n = sc.nextLine();

            try {
                int num = Integer.parseInt(n);

                if (num < 0&&num!=-1) {
                    System.out.println("Please input a valid decimal number:");
                    continue;
                }
                System.out.println("Your number is: " + num);
                if(num==-1){break;}
                int nb=0;
                int i=0;
                while(num>0){
                    int t_n=num%2;
                    nb=nb+t_n*(int)Math.pow(10,i);
                    num=num/2;
                    i++;
                }
                System.out.println(nb);

            } catch (NumberFormatException e) {
                System.out.println("Please input a valid decimal number:");
            }
        }

        sc.close();
    }
}