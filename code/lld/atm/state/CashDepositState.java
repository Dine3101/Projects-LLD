package code.lld.atm.state;

import code.lld.atm.Account;
import code.lld.atm.Cash;
import code.lld.atm.CashCollector;
import code.lld.atm.Machine;

import java.util.Map;
import java.util.Scanner;

public class CashDepositState implements State{
    private static final State instance=new CashDepositState();
    private CashDepositState(){}
    public static State getInstance(){
        return instance;
    }

    @Override
    public void performOperation() throws Exception {
        Scanner scanner=new Scanner(System.in);
        Map<Cash,Long> cashCountMap= CashCollector.collectCash();
        Map<Cash,Long> machineCashCounter=Machine.getCashCounter();
        Account account=Machine.getAccount();
        long amt=0;
        for(Map.Entry<Cash,Long> entry:cashCountMap.entrySet()){
            machineCashCounter.put(entry.getKey(),machineCashCounter.getOrDefault(entry.getKey(),0L)+entry.getValue());
            amt+=entry.getKey().getValue()*entry.getValue();
        }
        account.setBalance(account.getBalance()+amt);
        System.out.println("Amount deposited to your account!");
        System.out.print("Press Enter to proceed:");
        scanner.nextLine();
        System.out.println("Exiting...");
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
        throw new Exception();
    }

    @Override
    public long getBalance() throws Exception {
        throw new Exception();
    }

    @Override
    public void withDrawAmount(long amount, long balance, Map<Cash, Long> cashCountMap) throws Exception {
        throw new Exception();
    }

    @Override
    public void collectCash() throws Exception {
        throw new Exception();
    }
}
