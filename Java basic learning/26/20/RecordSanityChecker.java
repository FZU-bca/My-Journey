import java.io.*;

public class RecordSanityChecker {
    static public void main(String[] args) throws IOException {
        File f = new File("D:\\Java code\\10\\31\\untitled\\src\\StudentScore.txt");
        FileInputStream fis = new FileInputStream(f);
        InputStreamReader isr = new InputStreamReader(fis);
        BufferedReader br = new BufferedReader(isr);
        br.readLine();

        for (int i = 0; i < 210; i++) {
            String Line = br.readLine();
            String[] data = Line.trim().split("\\s+");

            if (data.length != 2) {
                System.out.println(Line);
            } else {
                String id = data[0];
                int b = Integer.parseInt(data[1]);

                if (id.length() != 9) {
                    System.out.println(Line);
                } else if (id.charAt(0) != 'T' || id.charAt(1) != '0' || id.charAt(2) != '0') {
                    System.out.println(Line);
                } else if (b > 100 || b < 0) {
                    System.out.println(Line);
                } else {
                    for (int j = 3; j < 9; j++) {
                        if (id.charAt(j) < '0' || id.charAt(j) > '9') {
                            System.out.println(Line);
                            break;
                        }
                    }
                }
            }
        }
        br.close();
    }
}
