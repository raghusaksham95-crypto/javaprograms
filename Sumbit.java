import java.util.Scanner;
class Sumbit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number");
        int num1 =sc.nextInt();
        System.out.print("Enter second number ");
          int num2 =sc.nextInt();
        while(num2!=0){
            int carry=num1&num2;
             num1= num1^num2;
            num2=carry<<1;
        }
        System.out.println("sum is "+num1);
    }
}
