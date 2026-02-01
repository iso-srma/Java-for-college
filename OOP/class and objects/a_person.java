

public class a_person {
    int age = 22;
    int weight = 56;
    String color = "Light";

    //behavoiur of a person in methods 

void eat(){
    System.out.println("I am Eating ");
}
void sleep(){
    System.out.println("I am Sleeping ");
}
    public static void main(String[] args) {
        a_person P = new a_person();
        System.out.println(P.age);
        System.out.println(P.weight);
        System.out.println(P.color);

        P.eat();
        P.sleep();
        
    }
}
