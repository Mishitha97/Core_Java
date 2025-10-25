package Java_Core.Abstraction;

public class carAccess extends car {

    @Override
    public void accelarator() {
        System.out.println("Its a 220 top speed");

    }

    @Override
    public void gear() {
        System.out.println("its a 6 speed Automatic gear  ");

    }

    public static void main(String args[]) {
        car cc = new carAccess();
        cc.accelarator();
        cc.Benz();
        cc.gear();
    }
}
