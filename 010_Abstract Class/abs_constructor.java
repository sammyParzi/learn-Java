abstract class AbsConst{
    AbsConst(String x){
        System.out.println(x);
    }
    abstract void m();
}
class Concrete1 extends AbsConst{
    Concrete1(String x){
        super(x);
    }
    // implement m()
    void m(){
        System.err.println("method");
    }
}