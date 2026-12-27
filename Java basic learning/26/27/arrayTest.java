
public class arrayTest {

	public static void main(String[] args) {
		int[][] B = {{2,3,4},{9,8,7},{5,6,7}};
		int[][] Bt = new int[B[0].length][B.length];
		for (int i = 0 ; i < B.length ; i++) {
			for(int j = 0; j < B[i].length; j++) {
				Bt[j][i] = B[i][j];
			}
		}
		for(int a = 0 ; a < Bt.length ; a++) {
			for(int b = 0 ; b <Bt[a].length ; b++) {
				System.out.print(Bt[a][b]+" ");
			}
			System.out.println();
		}
	}

}
