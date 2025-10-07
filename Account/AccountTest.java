package Account;
import java.util.Scanner;

public class AccountTest
{
    public static void main(String[] args)
    {
        Scanner input;
        Account myAccount;
        String theName;

        input = new Scanner(System.in);
        myAccount = new Account();
        System.out.printf("Initial name is: %s.\n", myAccount.getName());
        System.out.println("Insert a new name");
        theName = input.nextLine();
        myAccount.setName(theName);
        System.out.printf("Account current name is: %s.\n", myAccount.getName());
    }
}
