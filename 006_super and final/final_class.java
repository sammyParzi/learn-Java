final class FinC{
    void m(){
        System.out.println("Final class");
    }
}
class FTest{
    public static void main(String[] args) {
        FinC f = new FinC();
        f.m();
    }
}