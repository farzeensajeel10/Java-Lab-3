import java.util.Random;

public class Task5 {
    public static void main(String[] args) {

        Random rand = new Random();

        int count = 0;
        int number;
        int min = 101;
        int max = 0;

        while (count < 10) {
            number = rand.nextInt(100) + 1;

            System.out.println("Number: " + number);

            if (number < min) min = number;
            if (number > max) max = number;

            count++;
        }

        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }
}