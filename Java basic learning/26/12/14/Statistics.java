
public class Statistics {

	public static void main(String[] args) {
		int[] data= {10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30};
		int max=data[0];
		int min=data[0];
		int sum=0;
		double ave=0;
		for(int i=0;i<data.length;i++) {
			sum+=data[i];
			int data_1=data[i];
			if(data_1>max) {
				max=data_1;
			}
			if(data_1<=min) {
				min=data_1;
			}
			
		}
		ave=(double)sum/(double)data.length;
		double stand=0;
		double stand_1=0;
		double sum_2=0;
		for(int j=0;j<data.length;j++) {
			double tem_1=0;
			tem_1=(data[j]-ave)*(data[j]-ave);
			sum_2+=tem_1;
		}
		stand_1=sum_2/(((double)data.length)-1);
		stand=Math.sqrt(stand_1);
		System.out.println(max);
		System.out.println(min);
		System.out.println(ave);
		System.out.println(stand);
	}

}
