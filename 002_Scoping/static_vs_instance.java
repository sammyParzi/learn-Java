class Scope1{
    // instance block
    {
        System.out.println("Instance Block");
    }
    // static block
    static {
        System.out.println("Static Block");
    }
}
class Test{
    // instance block of Test
    {
        System.out.println("Instance Block of Test");
    }
    static {
        System.out.println("Static Block of Test");
    }
    public static void main(String[] args) {
        //Scope1 sc = new Scope1();
        //Class c1 = Class.forName("Scope1");
    }
}