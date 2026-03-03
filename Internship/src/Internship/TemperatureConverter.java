package Internship;
import java.util.Scanner;
public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double temp, result;

        System.out.println("Temperature Converter");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Enter your choice (1 or 2): ");
        choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter temperature in Celsius: ");
            temp = sc.nextDouble();
            result = (temp * 9 / 5) + 32;
            System.out.println(temp + " °C = " + result + " °F");
        } else if (choice == 2) {
            System.out.print("Enter temperature in Fahrenheit: ");
            temp = sc.nextDouble();
            result = (temp - 32) * 5 / 9;
            System.out.println(temp + " °F = " + result + " °C");
        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }

}
