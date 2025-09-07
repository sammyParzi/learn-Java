// Generic class
class MyGeneric<T>{
    private T obj;
    void setVal(T x){
        this.obj = x;
    }
    void display(){
        System.out.println(obj);
    }
}
// generic method
class UserInterface {
    public static <E> void display(E[] list) {    // generic method displaying the elements of an array
        for (int i = 0; i < list.length; i++)
            System.out.println(list[i] + ", ");
    }
}

class Gtest{
    public static void main(String[] args) {
        MyGeneric<String> ob = new MyGeneric<String>();
        String x = "Hello";
        ob.setVal(x);
        ob.display();
        String[] cities = {"Bengaluru", "Chennai"};
    	Integer[] codes = {12,14,15};
    	UserInterface.display(codes);
    	UserInterface.display(cities);
    }
}