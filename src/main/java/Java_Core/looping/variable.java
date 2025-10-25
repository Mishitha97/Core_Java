package Java_Core.looping;

import java.util.Scanner;

public class variable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 1000;
        System.out.println("initial balance"+ balance);

        System.out.println("Enter amount to deposit");
        int deposit = sc.nextInt();
        balance = balance + deposit;
        System.out.println("current balance after deposit:"+balance);

        System.out.println("Enter amount to withdraw");
        int withdraw = sc.nextInt();
        balance = balance + withdraw;
        System.out.println("current balance after withdraw:"+balance);


    }
}
