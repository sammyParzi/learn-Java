class ExCast{
    public static void main(String[] args) {
        double d = 21234.4657;
        System.out.println("double value: " + d);
        int i = (int) d;
        System.out.println("casted to int: " + i);
        //System.out.println(i instanceof int); incompatible comparision types
        String s = "HEllo";
        System.out.println(s instanceof String);
    }
}