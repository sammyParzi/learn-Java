class MyException extends Exception{
    MyException(String msg){
        super(msg);
    }
}
class ExcpTest{
    public static void main(String[] args) {
        try {
            throw new MyException("My Exception");
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
}