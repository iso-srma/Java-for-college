/*Instance  Blocks */

class C{
   int a = 10; static int b = 20;
    {
        System.out.println(a+" "+b);
        
    }
     public static void main(String[] args) {
    C r = new C();
  }
}

//Instance Block can access both non static member as welll as static member 