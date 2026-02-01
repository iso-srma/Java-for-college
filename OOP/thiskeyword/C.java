

 class C {
    C()
    {
        System.out.println("Hello its me ishwor ");
    }
    C(int a)
    {
        this();
        System.out.println(a);
    }
    public static void main(String[] args) {
        C r = new C(100);
    }
}
