class MultiCatch{
    static int div(int a, int b){
        try {
            return a/b;
        } catch (NullPointerException | ArithmeticException e) {
            System.out.println(e.toString());
            return -1;
        }
    }
    public static void main(String[] args) {
        // multiple catch in single catch block
        System.out.println(div(6, 0));
    }
}