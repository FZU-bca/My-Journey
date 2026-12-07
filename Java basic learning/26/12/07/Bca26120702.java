import java.util.Scanner;
public class Bca26120702 {
    static public void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int people=0;
        int sum=0;
        double average=0;
        int people_2=0;
        int max=-1;
        int min=101;
        while(true){
            System.out.println("please enter a score");
            int score=sc.nextInt();
            if(score>=0&&score<=100){
                sum+=score;
                people++;
                if(max<=score){
                    max=score;
                }
                if(min>=score){
                    min=score;
                }
                if(score>=60){
                    people_2++;
                }
                people++;
            }
            else{
                System.out.println("Please enter a correct score");
                continue;
            }
            if(max==-1){
                max=0;
            }
            if(min==101){
                min=0;
            }
            if(score==-1){
                break;
            }



        }
        average=(double)sum/(double)people;
        System.out.println(average);
        System.out.println(sum);
        System.out.println(people);
        System.out.println(people_2);
        System.out.println(min);
        System.out.println(max);

    }
}
