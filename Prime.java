import java.util.Scanner;
class Prime{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter start number ");
        int start = sc.nextInt();
        System.out.print("enter end number ");
        int end = sc.nextInt();
        for(int num=start;num<=end;num++){
            if(num<2){
                continue;
            }
            int count = 0;
            for(int i=2;i<=num/2;i++){
                if(num%i==0){
                    count++;
                    break;
                }
            }
            if(count== 0){
                System.out.print(num+" ");
            }
        }
    }
}
