import java.lang.*;
import java.io.*;
public class Buff {
    public static void main(String args[])
    {
        StringBuffer str= new StringBuffer("I learn");
        System.out.println("I love "+str);
        // Appending the CodePoint as String to the string
        // buffer
        str.appendCodePoint(83);
        // Printing the string again after
        // appending codePoint as string
        System.out.println("After appending CodePoint is = "
                +str);
    }

}
