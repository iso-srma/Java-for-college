/*constructor */
class A
{
    int age;
    String name;

    // A(){
    //     age = 222;
    //     name =Ishwor;
    // }
    
    void show()
    {
        System.out.println(name + "- " + age );//output null - 0//default constructor 
    }
}


public class B {
     public static void main(String[] args) {
        A ref = new A();
        ref.show();
      
     }
}
