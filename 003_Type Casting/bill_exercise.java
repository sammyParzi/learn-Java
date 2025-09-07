class Bill{
    int billId;
    int customerId;
    int discount;
    double billAmount;
    void discountedBill(){
        System.out.println("Discounted bill: " + (this.billAmount - this.billAmount*((double)this.discount/100)));
    }
    Bill(int billid, int custid, int discount, double billamt){
        billId = billid;
        customerId = custid;
        this.discount = discount;
        billAmount = billamt;
    }
}
class Exercise1 {
    public static void main(String[] args) {
        Bill b = new Bill(1001, 101, 2, 199.99);
        b.discountedBill();
        Bill b2 = new Bill(1002, 102, 4, 210.5);
        b2.discountedBill();
    }
}
