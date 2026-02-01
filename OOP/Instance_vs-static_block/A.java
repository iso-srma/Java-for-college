/*Instance block  */


//without object it is not called
//constructor banda pahila call hunxa 

 class A {
    A(){
         {      
        System.out.println("Default constructor ");
        
    }
    }
    {       //instance block
        System.out.println("I am a man with good stories");
        
    }
    public static void main(String[] args) {
        A r = new A();
    }
}
