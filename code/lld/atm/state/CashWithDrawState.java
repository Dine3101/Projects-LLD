package code.lld.atm.state;

import code.lld.atm.Account;
import code.lld.atm.Cash;
import code.lld.atm.CashDispenser;
import code.lld.atm.Machine;

import java.util.EnumMap;
import java.util.Map;
import java.util.Scanner;

public class CashWithDrawState implements State{
    private static final State instance=new CashWithDrawState();
    private CashWithDrawState(){}
    public static State getInstance(){
        return instance;
    }

    @Override
    public void performOperation() throws Exception {
        long amount=getWithDrawalAmount();
        if(amount==-1){
            System.out.println("Invalid amount entered!");
            Machine.setState(CardReleaseState.getInstance());
            return;
        }
        long balance=getBalance();
        Map<Cash,Long> cashCountMap=new EnumMap<>(Cash.class);
        withDrawAmount(amount,balance,cashCountMap);
        CashDispenser.dispenseCash(cashCountMap);
        Machine.setState(CardReleaseState.getInstance());
    }

    @Override
    public boolean isCardInserted() throws Exception {
        throw new Exception();
    }

    @Override
    public boolean validateCard(Account account) throws Exception {
        throw new Exception();
    }

    @Override
    public int displayOptions() throws Exception {
        throw new Exception();
    }

    @Override
    public void removeCard() throws Exception {
        throw new Exception();
    }

    @Override
    public long getWithDrawalAmount() throws Exception {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the amount to withdraw: ");
        long amount=-1;
        if(scanner.hasNextLong()){
            amount=scanner.nextLong();
        }
        return amount;
    }

    @Override
    public long getBalance() throws Exception {
        long balance=Machine.getAccount().getBalance();
        return balance;
    }

    @Override
    public void withDrawAmount(long amount, long balance, Map<Cash,Long> cashCountMap) throws Exception {
        if(amount>balance){
            System.out.println("Insufficient balance in your account!");
            Machine.setState(CardReleaseState.getInstance());
            return;
        }
        Machine.getAccount().setBalance(balance-amount);
        long remAmt=Machine.getCashWithDrawer().deduceAmount(amount,cashCountMap);
        Machine.getAccount().setBalance(balance-amount+remAmt);
        return;
    }

    @Override
    public void collectCash() throws Exception {
        throw new Exception();
    }
}
