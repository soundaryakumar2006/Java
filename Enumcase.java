enum Day
{
    mon,tue,wed,thu,fri,sat,sun;
}

public class Enumcase {
    Day day;

    public Enumcase(Day day)
    {
        this.day=day;
    }
    public void dayIsLike()
    {
        switch(day)
        {
            case mon:
                System.out.println("Aaaah wake eraly and catch bus go to clg!!!");
                break;
            case fri:
                System.out.println("Its holydayy!!!");
                break;
            default:
                System.out.println("I dont want goo!!!");
                break;
        }
    }

    public static void main(String args[])
    {
        String s="mon";
        Enumcase d = new Enumcase(Day.valueOf(s));
        d.dayIsLike();
    }
}
