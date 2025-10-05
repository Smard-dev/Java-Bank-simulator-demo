package Accounts;

public class LoanAccount extends Account {

    private long loan ;
    private long payment ;

    public LoanAccount(int id, String name, long inventory) {
        super(id, name, inventory);

    }

    public long loan(long wantedLoan) {
        if (inventory > 2000000000) {
            if (wantedLoan <= inventory * 2) {
                loan = wantedLoan;
                deposit(loan);
            } else System.out.println("your max loan is " + inventory * 2);
        }
        return inventory;

    }

    public long payments(){
        payment = (long) (loan * 1.25 / 24 );
        inventory -= payment;
        return inventory ;
    }

}
