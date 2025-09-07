class P{
    static int obj_count = 0;
    {
        obj_count++;
    }
    static int getCount(){
        return obj_count;
    }
}

class ObjCounter{
    public static void main(String[] args) {
        P o1 = new P();
        P o2 = new P();
        P o3 = new P();
        System.out.println("P has "+P.getCount()+" objects");
    }
}