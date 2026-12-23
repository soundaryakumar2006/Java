import java.io.*;
import java.lang.*;

public class Vars {
    public static String hi="i understand now how to use - ";//static var
    void show()
    {
        System.out.println("I master java");
    }
    public static void main(String args[])
    {
        System.out.println(Vars.hi+"Variablessss");
        Vars v=new Vars();//instant var
        v.show();
    }
}
