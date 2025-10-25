package Java_Core.variables;

import java.util.Scanner;

public class student{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name:");
        String Name = sc.nextLine();
        System.out.println("Enter the age");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the course");
        String course = sc.nextLine();
        System.out.println("Information of students:");
        System.out.println("Name: " + Name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}
