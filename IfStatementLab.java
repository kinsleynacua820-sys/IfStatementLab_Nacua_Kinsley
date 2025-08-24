import java.util.Scanner;
public class IfStatementLab {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("1. ");
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if (age <=13) {
        System.out.println("You are a child.");

        } else if (age <=19) {
            System.out.println("You are a teenager.");

        } else {
            System.out.println("You are an adult.");
        }

        System.out.print("2. ");
        System.out.print("Enter the temperature in Celsius: ");
        double temp = input.nextDouble();

        if (temp <0) {
            System.out.println("Freezing point.");

        } else if (temp <= 25) {
            System.out.println("Normal weather.");
        } else {
            System.out.println("Hot weather.");
        }
        System.out.print("3. ");
        System.out.print("Enter your test score from (0-100:) ");

        int score = input.nextInt();
        if (score >= 90) {
            System.out.println("Exellent.");
        } else if (score >= 75) {
            System.out.println("Good");
        } else {
            System.out.println("Needs improvement");
        }

        System.out.print("4. ");
        System.out.print("Enter radius of the circle: ");

        double radius = input.nextDouble();
        if (radius >0) {
            double area = Math.PI * radius;
            double circumference = 2 * Math.PI * radius;

            System.out.println("Area = " + area);
            System.out.println("Circumference = " + circumference);

        } else {
            System.out.println("Invalid radius.");
        }

        System.out.print("5. ");
        System.out.print("Enter an integer: ");
        int num = input.nextInt();
        if (num % 2 == 0) {
            System.out.println(num + " is Even.");
        } else {
            System.out.println(num + " is Odd.");
        }

    }

}
