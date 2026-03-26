import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        float firstNumberFarzeen = sc.nextFloat();

        System.out.print("Enter second number: ");
        float secondNumberFarzeen = sc.nextFloat();

        float sum = firstNumberFarzeen + secondNumberFarzeen;
        float diff = firstNumberFarzeen - secondNumberFarzeen;
        float product = firstNumberFarzeen * secondNumberFarzeen;
        float quotient = firstNumberFarzeen / secondNumberFarzeen;

        System.out.printf("Sum: %.2f\n", sum);
        System.out.printf("Difference: %.2f\n", diff);
        System.out.printf("Product: %.2f\n", product);
        System.out.printf("Quotient: %.2f\n", quotient);
    }
}