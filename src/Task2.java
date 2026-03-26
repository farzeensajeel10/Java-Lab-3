import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter height (meters): ");
        float heightFarzeen = sc.nextFloat();

        System.out.print("Enter weight (kg): ");
        float weightFarzeen = sc.nextFloat();

        double bmi = weightFarzeen / Math.pow(heightFarzeen, 2);

        System.out.printf("BMI: %.2f\n", bmi);

        if (bmi < 16) {
            System.out.println("Starvation");
        } else if (bmi < 17) {
            System.out.println("Emaciation");
        } else if (bmi < 18.5) {
            System.out.println("Underweight");
        } else if (bmi < 23) {
            System.out.println("Normal (low)");
        } else if (bmi < 25) {
            System.out.println("Normal (high)");
        } else if (bmi < 27.5) {
            System.out.println("Overweight (low)");
        } else if (bmi < 30) {
            System.out.println("Overweight (high)");
        } else if (bmi < 35) {
            System.out.println("Obesity 1");
        } else if (bmi < 40) {
            System.out.println("Obesity 2");
        } else {
            System.out.println("Obesity 3");
        }
    }
}
