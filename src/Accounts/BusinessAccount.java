package Accounts;

public class BusinessAccount extends Account {

    public BusinessAccount(int id, String name, long inventory) {
        super(id, name, inventory);

    }

    @Override
    public void withdraw(long withdraw) {
        if (withdraw < inventory - 15000) {
                inventory = (long) (inventory - withdraw * 1.015);
        }
        else System.out.print("you don't have enough money");
    }

}
