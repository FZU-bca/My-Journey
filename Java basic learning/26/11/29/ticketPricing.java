public class ticketPricing {
    public static void main(String[] args) {
        int x=2;
        int y=2;
        int m=1;
        int z=1;
        int sum_p=6;
        int day=5;
        int time=18;
        int basic=40;
        double price_x=0;
        double price_y=0;
        double price_m=0;
        double price_z=0;
        double total_price=0;
        if(x!=0) {
            price_x=x*40*0.7;
        }
        if(z!=0) {
            price_z=z*40*0.75;
        }
        if(y!=0) {
            price_y=y*40;
        }
        if(m!=0) {
            price_m=m*40;
        }
        total_price=price_x+price_y+price_m+price_z;
        if(9<=time&&time<=12) {
            total_price=total_price-sum_p*10;
        }
        else if(time>12&&time<=17) {
            total_price=total_price-sum_p*5;
        }
        else if(time>17&&time<=24) {
            total_price=total_price;
        }
        else {
            System.out.println("error input");
        }
        if(day==6||day==7) {
            total_price=total_price+sum_p*5;
        }
        if(m!=0) {
            total_price=total_price-m*5;
        }
        if(sum_p>=5) {
            total_price=total_price*0.9;
        }
        System.out.println(total_price);

    }



}
