package Java_Core.Controlstmts;

import java.util.Scanner;

public class demoif {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the age");
        int age = scan.nextInt();


        if(age>20 ) {
            System.out.println("you are not allowed");
        }
            else {
            if (age >= 13 && age <= 19) {
                System.out.println("you are a teenager .Go to left side for swimming");
            } else if (age >= 12) {
                System.out.println("you are kid . go to right side for swimming ");
            } else {
                System.out.println("you are not allowed");
            }
        }}}






