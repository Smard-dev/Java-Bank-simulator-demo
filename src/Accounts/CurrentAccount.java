package Accounts;
// حساب جاری
public class CurrentAccount extends Account {

    public CurrentAccount(int id, String name, long inventory) {
        super(id, name, inventory);
    }


    @Override
    public void withdraw(long withdraw) {
        if (withdraw < inventory - 15000) {
            if (withdraw < 10000000) inventory -= withdraw;
            else System.out.print("you can't withdraw more than 10000000");
        }
        else System.out.print("you don't have enough money");
    }
}