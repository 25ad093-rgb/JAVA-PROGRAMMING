abstract class Payment {
    double amount;
    Payment(double amount) {
        this.amount = 1000;
    }
    abstract void makePayment();
}
class UPI extends Payment {
    UPI() {
        super(2000.00);
    }
    @Override
    void makePayment(){
        System.out.println("UPI Payment");
        System.out.println("Paid Amount: " + amount);
        System.out.println("Payment successful using UPI");
    }
}
class CreditCard extends Payment {
    CreditCard(){
        super(3000.80);
    }
    @Override
    void makePayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Paid Amount: " + amount);
        System.out.println("Payment successful using Credit Card");
    }
}
class NetBanking extends Payment {
    NetBanking() {
        super(4000.70);
    }
    @Override
    void makePayment(){
        System.out.println("Net Banking Payment");
        System.out.println("Paid Amount: " + amount);
        System.out.println("Payment successful using Net Banking");
    }
}
public class Main14{
    public static void main(String[] args) {
        UPI u = new UPI();
        u.makePayment();
        System.out.println();
        CreditCard c = new CreditCard();
        c.makePayment();
        System.out.println();
        NetBanking n = new NetBanking();
        n.makePayment();
    }
}