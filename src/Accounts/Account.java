package Accounts;

public class Account {
    protected int id;
    protected String name;
    protected long inventory;

    public Account(int id, String name, long inventory) {
        this.id = id;
        this.name = name;
        this.inventory = inventory;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getInventory() {
        return inventory;
    }

    public void setInventory(long inventory) {
        this.inventory = inventory;
    }

    public void deposit(long deposit) {
        inventory = inventory + deposit;

    }

    public void withdraw(long withdraw) {
        if (withdraw < inventory - 15000) {
            if (withdraw < 10000000) {
                inventory = (long) (inventory - withdraw * 1.02);
            } else System.out.print("you can't withdraw more than 10000000");
        }
        else System.out.print("you don't have enough money");
    }

    public void showInventory(){
        System.out.println(
                "****************************************"+
                "\n" + " name : "+ name +"\n" +
                " ID : "+ id +"\n" +
                " Inventory : "+ inventory +
                "\n***************************************\n");
    }
}
