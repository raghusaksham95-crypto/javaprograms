import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number");
        double num1= sc.nextDouble();
        System.out.print("Enter second number");
        double num2= sc.nextDouble();
        System.out.println("Enter your choice");

        System.out.println("1 Addition");
        System.out.println("2 Subtraction");
        System.out.println("3 Multiplication");
        System.out.println("4 Division");
        System.out.println("5 Modulus");

        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println(num1+num2);
                break;
            case 2:
                System.out.println(num1-num2);
                break;
            case 3:
                System.out.println(num1*num2);
                break;
            case 4:
                System.out.println(num1/num2);
                break;
            case 5:
                System.out.println(num1%num2);
                break;
            default:
                System.out.println("not valid choice");
        }
    }
}
