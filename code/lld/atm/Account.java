package code.lld.atm;

public class Account {
    private final long id;
    private long balance;
    private final int pin;

    Account(long id,long balance,int pin){
        this.id=id;
        this.balance=balance;
        this.pin=pin;
    }

    public long getId() {
        return id;
    }

    public long getBalance() {
        return balance;
    }

    public void setBalance(long balance){
        this.balance=balance;
    }
    public int getPin() {
        return pin;
    }
}
