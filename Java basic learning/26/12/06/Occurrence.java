import java.util.Scanner;
public class Occurrence {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String s1=new String("");
		System.out.println("Please enter a sentence");
		while(true) {
		s1=sc.nextLine();
		if(s1=="END") {
			sc.close();
			break;
			
		}
		
		String[] words=s1.split(" ");
		System.out.println("Number of words: "+words.length);
		int num_1=0;
		int num_2=0;
		int num_3=0;
		int count=0;
		for(int i=0 ; i<=words.length-1;i++) {
			String new_words=new String (words[i]);
			num_1=num_1+new_words.length();
			String aeiou="aeiouAEIOU";
			for(int a=0;a<=new_words.length()-1;a++) {
				char c=new_words.charAt(a);
				if(aeiou.indexOf(c)!=-1) {
					count++;
					num_2=count;
				}
			}
			
		}
		num_3=num_1-num_2;
		System.out.println("Number of vowels: "+num_2);
		System.out.println("Number of non-vowels: "+num_3);
		}
		
	
		

	}

}
