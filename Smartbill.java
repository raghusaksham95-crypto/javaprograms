import java.util.Scanner;
class Smartbill {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.print("enter item price");
         double price =sc.nextDouble();
          System.out.print("enter quantity ");
         int qty = sc.nextInt();
         double total=price*qty;
        double discount =0;

        if(total>=5000){
              discount= total*0.10;
        }
        else if(total>=2000){
            discount =total*0.05;
        }
          double discountedAmount =total-discount;
         double gst= discountedAmount*0.18;
         double finalAmount= discountedAmount+gst;
        System.out.println("total bill is " +total);
        System.out.println("discount is "+discount);
        System.out.println("GST=" +gst);
        System.out.println("final amount is " +finalAmount);
    }
}
