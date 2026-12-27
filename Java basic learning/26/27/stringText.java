import java.util.Scanner;
public class stringText {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String reads = new String();
		String vowel = new String("aeiouAEIOU");
		while(true) {
			System.out.println("Please input a string");
			System.out.println("Please input quit for exit");
			reads = sc.nextLine();
			boolean flag2 = false;
			if(reads.equals("quit")) {
				break;
			}
			boolean flag = false;
			if(reads.length()>3){
				flag = true ;
			}
			String tem = new String();
			while(flag) {
				tem = reads.substring(0,3);
				reads = reads.substring(3);
				for(int a = 0; a <tem.length() ; a++) {
					char c = tem.charAt(a);
					if(vowel.indexOf(c)!=-1) {
						System.out.println(tem);
						flag2 = true;
					}
				}
				if(reads.length()<3){
					flag = false ;
				}
			}
			if(!flag) {
				for(int j = 0 ; j <reads.length() ; j++) {
					char c = tem.charAt(j);
					if(vowel.indexOf(c)!=-1) {
						System.out.println(tem);
						flag2 = true;
				}
			}
			if(!flag2){
				System.out.println("No Found");
			}
				
		}

	}
	}
}
