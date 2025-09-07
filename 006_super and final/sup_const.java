class P{
    P(){
        System.out.println("P class no arg");  //Implicit super constructor P() is undefined for default constructor. Must define an explicit constructor
    }
    P(int x){
        System.out.println("P class parameterized constructor");
    }
}

class C extends P{
    public static void main(String[] args) {
        C ob  = new C();
    }
}