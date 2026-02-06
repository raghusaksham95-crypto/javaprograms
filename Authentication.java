import java.util.Scanner;
class Authentication {
    public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);

        String username="saksham";
        String password="Saksham@2006";
        int attempts =0;
        while(attempts <3){
            System.out.print("Enter username ");
              String u=sc.next();
            System.out.print("Enter password ");
             String p=sc.next();

            if(u.equals(username)&&p.equals(password)){
                System.out.println("login successful");
                return;
            }
            else{
                System.out.println("wrong credentials");
                attempts++;
            }
        }
        System.out.println("Account locked after 3 attempts");
    }
}

