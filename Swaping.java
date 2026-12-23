import java.util.Scanner;

public class Swaping {
    public int[] swap(int a,int b)
    {
        int temp=a;
        a=b;
        b=temp;

        return new int[]{a,b};
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a: ");
        int a=sc.nextInt();
        System.out.println("Enter b: ");
        int b=sc.nextInt();
        System.out.println("a"+a+"b"+b);
        Swaping s=new Swaping();
        int[] res = s.swap(a,b);
        a=res[0];
        b=res[1];

        System.out.println("After swapping a"+a+"b"+b);
    }

}
