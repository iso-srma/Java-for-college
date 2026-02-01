class A {
    int a = 10;
    A(){
        System.out.println("Hello Learner from super  >>>>>");
    }
}
class B extends A{
    int a = 20;
    B(){
        
        System.out.println("Hello Learner >>>>>");
    }
 
}



public class a_test {
    public static void main(String[] args) {
        B r = new B();
        
    }
}