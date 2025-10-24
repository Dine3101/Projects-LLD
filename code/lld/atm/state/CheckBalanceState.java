package code.lld.atm.state;

import code.lld.atm.Account;
import code.lld.atm.Cash;
import code.lld.atm.Machine;

import java.util.Map;
import java.util.Scanner;

public class CheckBalanceState implements State{
    private static final State instance=new CheckBalanceState();
    private CheckBalanceState(){}
    public static State getInstance(){
        return instance;
    }

    @Override
    public void performOperation() throws Exception {
        Scanner scanner=new Scanner(System.in);
        System.out.println("The balance in your account: "+getBalance());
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
        return Machine.getAccount().getBalance();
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
