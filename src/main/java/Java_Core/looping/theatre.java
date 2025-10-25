package Java_Core.looping;

public class theatre {
    public static void main(String[] args) {
        int seats = 10;

        System.out.println("Theatre seating (1=occupied) (0=empty)");
        for (int i = 1; i <= seats; i++)
            if (i % 2 != 0) {
                System.out.print("1");
            } else {
                System.out.print("0");
            }

    }
}