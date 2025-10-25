package Java_Core.Controlstmts;


import java.util.Scanner;

public class wonderla_if {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the age");
        int age=scan.nextInt();
        if(age>=20)
        {
            System.out.println("welcom to wonderla");
            System.out.println("Thrilling Gamed Available");
            String Gender=scan.next();
            if(Gender.equalsIgnoreCase("male"))
//            if(Gender.equals("male") || (Gender.equals("Male")))
            {
                System.out.println("go to swim");
            }
            else
            {
                System.out.println("we cannot go");
            }
        }
        else
        {
            System.out.println("we are not go to any games");
        }


    }
}
