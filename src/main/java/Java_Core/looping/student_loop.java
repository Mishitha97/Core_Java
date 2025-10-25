package Java_Core.looping;

import java.util.Scanner;

public class student_loop {
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);
        int student = 0;
        int mark;
        int failcount = 0;

        do {
            System.out.println("student mark");
            mark = scan.nextInt();

            if (mark < 35) {
                System.out.println("fail");
                failcount++;
            } else {
                System.out.println("pass");
            }
            student++;
        }

        while (student < 3);
        System.out.println("no of fails" + failcount);
    }
}
