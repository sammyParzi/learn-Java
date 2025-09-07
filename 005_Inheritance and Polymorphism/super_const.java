// Implicit Super class constructor
class Parent{
    private String name;
    Parent(String name){
        this.name = name;
    }
    void m(int a, int b){
        System.err.println(a + b);
    }
    String getname(){
        return this.name;
    }
}

class Child extends Parent{
    Child(String name){
        super(name);
    }
}

class Soln2{
    public static void main(String[] args) {
        Child c = new Child("Devara");
        System.out.println(c.getname());
    }
}