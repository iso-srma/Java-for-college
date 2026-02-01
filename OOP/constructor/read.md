# Constructor 
Constructor  is a special type of methos whose name is a same as class name 

note 1):The main purpose of constructor is initialize the object 

note 2):Every java class has a constructor.i.e,default constructor 

note 3):A constructor is automatically called at the time of object creation.

note 4):A constructor never contain any return_type including void.

syntax:

class class-name
                {
                    class-name();
                }



                Types of constructor 

                1)Default constructor ->A constructor which doesnot have any parameter is called default constructor 

                syntax :
                class A 
                {
                    a()
                    {

                    }
                }

                note :
                class A              class A
                {                      {
                        --------- ->      A()       
                }                          {}
                                       }


            2) Parameterized Constructor 

            -> A Constructor throughh which we can pass one or more parameters is called parameterized constructor .

            syntax :

            class A {
                A(int x , String y)
                {

                }
            }    