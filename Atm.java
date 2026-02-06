import java.util.Scanner;
class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your bank balance ");
        int balance=sc.nextInt();
        System.out.print("Enter the withdrawl amount");
        int withdraw=sc.nextInt();
        if(withdraw%100== 0 && (balance-withdraw)>=1000){
            balance=balance-withdraw;
            System.out.println("Withdrawl successful");
            System.out.println("Remaining balance is "+balance);
        }
        else{
            System.out.println("Withdrawal failed");
        }
    }
}
