class VarArgs{
    static String meth(String...args){
        String store = "";
        for (String s : args) {
            store += s + " ";
        }
        return store;
    }
    public static void main(String[] args) {
        System.out.println(meth("arg1", "arg2", "arg3"));
    }
}