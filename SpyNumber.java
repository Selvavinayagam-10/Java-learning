import java.util.Scanner;

public class SpyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int sum = 0, product = 1;

        while(num > 0) {
            int rem = num % 10;
            sum += rem;
            product *= rem;
            num /= 10;
        }

        if(sum == product)
            System.out.println("Spy Number");
        else
            System.out.println("Not Spy Number");
    }
}