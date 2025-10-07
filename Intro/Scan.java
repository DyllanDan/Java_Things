import  java.util.Scanner;

public class Scan
{
    public static void main(String[] args)
    {
        int i;
        int j;
        int sum;
        Scanner input;
        
        input = new Scanner(System.in);

        System.out.println("First number of sum:");
        i = input.nextInt();
        System.out.println("Second number of sum:");
        j = input.nextInt();
        sum = i + j;
        System.out.printf("The sum is: %d%n", sum);
    }
}