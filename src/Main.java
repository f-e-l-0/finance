import java.util.Scanner;


public class Main {


    public static void main(String[] args) {

        /// 1. user can log in
        /// 2.user can check their account balance
        /// 3. user can deposit money into their account
        /// 4.user can transfer funds to another account

        /// 1.user input their username and pin
        /// 2.validate username and pin if correct show menu
        /// a.check balance-return user account balance
        /// b.deposit   A- accept amount to be deposited and credit user account
        /// c.transfer to another account - input amount and account where money is to be sent,check if user balance is sufficient

        Scanner scanner = new Scanner(System.in);

        Account account =new Account("001",500,AccountStatus.ACTIVE);


        /* user object */
        User storedUser = new User();
        storedUser.setFirstName("felix");
        storedUser.setLastName("Ochieng'");
        storedUser.setPin("1234");
        storedUser.setEmail("stephen@gmail.com");

        System.out.print("Enter your first  name:");
        String firstName = scanner.nextLine();
        System.out.print("Enter your lastname:");
        String lastName = scanner.nextLine();
        System.out.print("Enter your pin:");
        String pin = scanner.nextLine();
        System.out.print("Enter your email:");
        String email = scanner.nextLine();
if (!storedUser.isValidDetails()){
    System.out.println("please correct the above details");
    return;
}else{

        System.out.println("welcome"+storedUser.getFirstName() +"  " +storedUser.getLastName());


            while (true) {
                System.out.println("======MENU=====");
                System.out.println("1.check balances");
                System.out.println("2.Deposit funds");
                System.out.println("3.Transfer to a different account");
                System.out.println("4.Exit");
                System.out.println("select an option");
                int choice= scanner.nextInt();

                switch (choice){
                    case 1:
                        
                        System.out.println("001 account balance is"+ account.getAccountBalance());

                        break;
                    case 2:
                        System.out.println();


                }
            }



            }


    }
}
