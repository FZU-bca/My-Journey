import java.util.Scanner;
public class ModuleCode {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        while(!word.equals("STOP")&&!word.equals("stop")) {
            if(word.indexOf("CS")!=-1) {
                System.out.println(word+" is a valid code in year "+word.charAt(2));
            }
            else if(word.indexOf("EE")!=-1) {
                System.out.println(word+" is a valid code in year "+word.charAt(2));
            }
            else if(word.indexOf("BI")!=-1) {
                System.out.println(word+" is a valid code in year "+word.charAt(2));
            }
            else if(word.indexOf("MT")!=-1) {
                System.out.println(word+" is a valid code in year "+word.charAt(2));
            }
            else if(word.indexOf("CH")!=-1) {
                System.out.println(word+" is a valid code in year "+word.charAt(2));
            }
            else if(word.indexOf("CI")!=-1) {
                System.out.println(word+" is a valid code in year "+word.charAt(2));
            }
            else if(word.indexOf("BS")!=-1) {
                System.out.println(word+" is a valid code in year "+word.charAt(2));
            }
            else {
                System.out.println("Invalid module code ");
            }
            word=sc.nextLine();
        }
        sc.close();

    }


}
