class Bank {

    void interestRate() {
        System.out.println("General Interest Rate");
    }
}

class SBI extends Bank {

    @Override
    void interestRate() {
        System.out.println("SBI Interest Rate = 7%");
    }
}

class HDFC extends Bank {

    @Override
    void interestRate() {
        System.out.println("HDFC Interest Rate = 8%");
    }
}

public class BankDemo {

    public static void main(String[] args) {

        SBI s = new SBI();
        s.interestRate();

        HDFC h = new HDFC();
        h.interestRate();
    }
}