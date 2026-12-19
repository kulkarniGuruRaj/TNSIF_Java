package org.tnsif.cg.c2tc.oops;



class Bank {
    void getLoanInterestRate() {
        System.out.println("Default interest rate is 6.5%");
    }
}

class KBL extends Bank {
    @Override
    void getLoanInterestRate() {
        System.out.println("KBL loan interest rate is 7%");
    }
}

class HDFC extends Bank {
    @Override
    void getLoanInterestRate() {
        System.out.println("HDFC loan interest rate is 7.5%");
    }
}

public class MethodOverridingDemo {
    public static void main(String[] args) {
        Bank bankRef;

        bankRef = new KBL();
        bankRef.getLoanInterestRate();

        bankRef = new HDFC();
        bankRef.getLoanInterestRate();
    }
}