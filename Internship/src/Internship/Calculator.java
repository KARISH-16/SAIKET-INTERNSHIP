package Internship;
import java.util.*;
import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Calculator {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double ans;
        while(true){

        System.out.println("Arithmetic operations");
        System.out.println("ADDITION");
        System.out.println("SUBTRACTION");
        System.out.println("MULTIPLICATION");
        System.out.println("DIVISION");
        System.out.println("enter your choice:");
        try{
            int choice=sc.nextInt();
            System.out.println("enter no1:");
            int no1 = sc.nextInt();
            System.out.println("enter no2:");
            int no2 = sc.nextInt();
            switch (choice){
                case 1:
                    ans = no1 + no2;
                    System.out.printf("Ans: %d + %d = %.2f\n", no1, no2, ans);
                    break;
                case 2:
                    ans = no1 - no2;
                    System.out.printf("Ans: %d - %d = %.2f\n", no1, no2, ans);
                    break;
                case 3:
                    ans = no1 * no2;
                    System.out.printf("Ans: %d * %d = %.2f\n", no1, no2, ans);
                    break;
                case 4:
                    if (no2 == 0) {
                        System.out.println("Error: Cannot divide by zero.");
                    } else {
                        ans = (double) no1 / no2;
                        System.out.printf("Ans: %d / %d = %.2f\n", no1, no2, ans);
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter valid numbers.");
                sc.next();
            }
        }

            }

            }

