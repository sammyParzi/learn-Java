class P{
    // parent class
    int summ(int a, int b){
        return a + b;
    }
    int mult(int a, int b){
        return a*b;
    }
}
class C extends P{
    // Child class
    public int mult(int a, int b){
        return a%b;
    }
    void disp(){
        System.out.println("Child class");
    }
}
class Soln{
    public static void main(String[] args) {
        P p = new P();
        P c = new C();
        System.out.println(c.summ(3, 4));
        System.out.println(p.mult(5, 3));
        System.out.println(c.mult(5, 3));
    }
}