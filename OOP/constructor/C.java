

class A{
    int a ; String b; boolean c;
    A()//Default
    {
         a = 100;
         b = "Ishwor ";
         c = true;
    }
    void display()
    {
        System.out.println(a + " " +b+ " " + c);
    }

}

public class C {
    public static void main(String[] args) {
         A r = new A();
        r.display();
    }
}
