/*Static Blocks */

class B{
   int a = 10;static b = 20;
   static {//static without object it is firstly called bcz it deals with class
        System.out.println("I am a boy with good stories");
        // System.out.println(a);cannot run because static block only access static variable ,here we are trying to access nonstatic variable so it throws error 
        System.out.println(b);//static block only access static variable 
    }
     public static void main(String[] args) {
    
  }
}