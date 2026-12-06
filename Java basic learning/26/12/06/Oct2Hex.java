import java.util.Scanner;
public class Oct2Hex {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String s1=new String("");
		System.out.println("Please enter a octal number");
		s1=sc.nextLine();
		boolean bool=false;
		while(bool==false) {
			if(s1.indexOf('8')!=-1||s1.indexOf('9')!=-1) {
				System.out.println("Error happens, please enter again");
				bool=false;
				s1=sc.nextLine();				
			}
			else {
				bool=true;
			}
		}
		try {
			int num=Integer.parseInt(s1);
		}
		catch(Exception e) {
			System.out.println("Error enter form, please entyer again");
			s1=sc.nextLine();
		}
		int num=Integer.parseInt(s1);
		int answer_1=0;
		int n=0;
		while(num>0) {
			int i=0;
			i=num%10;
			num=num/10;
			int add=(int)(i*Math.pow(8, n));
			answer_1=answer_1+add;
			n++;
		}
		String Ex=new String("0123456789ABCDEF");
		String answer_2=new String("");
		while(answer_1>0) {
			int i=0;
			i=answer_1%16;
			char a=Ex.charAt(i);
			answer_2=a+answer_2;
			answer_1=answer_1/16;
		}
		System.out.println(answer_2);
		sc.close();
		
		
	}

}
