abstract class animal //yo  pani abstract hunxa 
{
    void legs()
    {
        System.out.println("Animals have legs");
    }
   abstract void sound();//abstract method ko body hudaiina 
   abstract void eat();//yo pani abstarct banauna parxa 

   //action common to all animals but different in implementation

}

class Dog extends animal
{   @Override
    void sound()
    {
        System.out.println("Dog barks Bow Bow");
    }
    void eat()
    {
        System.out.println("Dog eats meat and bones");
    }
}

class Cow extends animal
{   @Override
    void sound()
    {
        System.out.println("Cow barks Ooo Ooo");
    }
    void eat()
    {
        System.out.println("Cow eats grass");
    }
}

class absClass {
    public static void main(String[] args) {
        
    }
}