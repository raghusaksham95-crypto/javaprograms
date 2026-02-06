import java.util.Scanner;
class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number ");
        int num = sc.nextInt();
        int temp=num;
        int reverse=0,sum =0, count=0;

        while(temp!= 0){
            int digit=temp%10;
            reverse= reverse*10+digit;
            sum= sum+digit;
            count++;
            temp= temp/10;
        }
        System.out.println("reverse is "+reverse);
        System.out.println("Sum of digits is "+sum);
        System.out.println("number of digits are" +count);
    }
}
