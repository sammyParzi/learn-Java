enum Subject {
    Math(20), Physics(40), Biology(30), Chemistry(45);
    private int book_count;
    Subject(int book_count){
        this.book_count = book_count;
    }
    void getCount(){
        System.out.println("Book count: "+book_count);
    }
}

class Test{
    public static void main(String[] args) {
        Subject.Biology.getCount();
    }
}