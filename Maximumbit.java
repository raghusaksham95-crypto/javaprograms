import java.util.Scanner;
class Maximumbit {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter first number ");
           int a=sc.nextInt();
        System.out.print("enter second number ");
         int b=sc.nextInt();
        int diff=a-b;
        int k=(diff>>31)&1;
        int max=a-k*diff;
        System.out.println("maximum is "+max);
    }
}
