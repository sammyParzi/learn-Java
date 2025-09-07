class Block {
    static{
        System.out.println("This block executes only once when the class is loaded");
    }
    {
        System.out.println("Instance block, executes at each object creation");
    }
}

class BlockTest{
    public static void main(String[] args) {
        Block b1 = new Block();
        Block b2 = new Block();
        Block b3 = new Block();
    }
}