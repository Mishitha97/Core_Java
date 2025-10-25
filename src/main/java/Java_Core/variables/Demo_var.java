package Java_Core.variables;


public class Demo_var {
    //Instance, local, global, static variables

    static  String name="MISHITHA";    //Static variables


    int age=20;

    public void Sona()
    {
        String college_name="Sona College";
        System.out.println("MY college name is :"+college_name);
        System.out.println("Age is:"+age);

    }



    public static void main(String[] args) {
        System.out.println("my name is :"+name);
        //we can create the object of class
        // classname userdefinedname=new classname();
        Demo_var dv= new Demo_var();
        dv.Sona();

        String place="Salem";
        System.out.println("Place is "+place); //global


    }
}
