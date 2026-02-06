import java.util.Scanner;
class Checkingnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. ");
        int num = sc.nextInt();
        if(num>=0){
            System.out.println("no.is positive");
        }
        else{
            System.out.println("no. is negative");
        }
        if(num%2 == 0){
            System.out.println("no. is even");
        }
        else{
            System.out.println("no. is odd");
        }
        if(num%5 == 0&& num%7== 0){
            System.out.println("divisible by both 5 and 7");
        }
        else{
            System.out.println("not divisible by 5 and 7");
        }
    }
}
