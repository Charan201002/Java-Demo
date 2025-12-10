interface Grandfather
{
    void grandfather(String name ,int age);
}
interface father extends Grandfather
{
    void father(String name ,int age);
}
class child1 implements father
{

    public void father(String name ,int age)
    {
        System.out.println("Father name is: "+name +", and age is :"+age);
    }
    public void grandfather(String name ,int age)
    {
        System.out.println("Grand father name is: "+name +", and age is :"+age);
    }
}

public class ex4interface {
    public static void main(String[] args)
    {
        child1 obj=new child1();
        obj.father("abc",45);
        obj.grandfather("xyz",66);
    }
}
