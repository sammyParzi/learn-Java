class Outer{
    class Inner{
        void innerDevil(){
            System.out.println("Inner Class entered!");
        }
    }
    void meth() {
        Inner in = new Inner();
        in.innerDevil();
    }
}

public class Test {
    public static void main(String[] args) {
        Outer o = new Outer();
        o.meth();
        // Accessing directly outside from Outer class
        Outer.Inner inn = o.new Inner();
        inn.innerDevil();
    }    
}