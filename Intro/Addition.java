package Intro;
import java.util.Scanner;

public class Addition
{
    public static void main(String[] args)
    {
        Scanner input;
        int num1;
        int num2;
        int total;

        input = new Scanner(System.in);
        
        System.out.println("Type a number: ");
        num1 = input.nextInt();
        System.out.println("Type another number: ");
        num2 = input.nextInt();

        if (num1 > num2)
            System.out.printf("%d is greater than %d.\n", num1, num2);
        else if (num1 < num2)
            System.out.printf("%d is greater than %d.\n", num2, num1);
        else if (num1 == num2)
            System.out.printf("%d is equal to %d.\n", num2, num1);
        total = num1 + num2;
        System.out.printf("the sum is: %d", total);
       
    }
}
