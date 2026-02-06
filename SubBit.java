
import java.util.Scanner;
class SubBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number ");
          int a=sc.nextInt();
        System.out.print("enter second number ");
        int b=sc.nextInt();
             b=~b+1;                                       // two's complement
        while (b != 0) {
            int carry=a&b;
            a=a^b;
            b=carry<<1;
        }
        System.out.println("result is " + a);
    }
}
