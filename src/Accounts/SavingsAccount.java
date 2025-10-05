    package Accounts;

    public class SavingsAccount extends Account {
        public SavingsAccount(int id, String name, long inventory) {
            super(id, name, inventory);
        }

        public long profit() {
        inventory *= (long) 1.07;
        return inventory;
        }
    }
