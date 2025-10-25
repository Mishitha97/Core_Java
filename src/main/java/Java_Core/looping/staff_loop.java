package Java_Core.looping;

import java.util.Scanner;

public class staff_loop {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int staff = 0;
        int time = 0;
        int count = 0;
        do {
            System.out.println(staff + "login");
            time = scan.nextInt();
            if (time > 10) {
                System.out.println("late");
                count++;
            } else {
                System.out.println("on time");
            }
            staff++;
        }
            while(staff < 2);
            System.out.println("this month late comer"+count);
        }

    }

