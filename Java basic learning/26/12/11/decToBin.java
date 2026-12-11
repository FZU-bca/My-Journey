package lecture11;
import java.util.Scanner;
public class decToBin
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a number to convert to binary:");
		String number = new String("");
		int num = Integer.parseInt(sc.nextLine());

		System.out.println("Num: " + num);
		while(num > 0)
		{
			number = num%2 + number;

			num = num/2;
		}
		System.out.println("Binary number: " + number);
	}
}