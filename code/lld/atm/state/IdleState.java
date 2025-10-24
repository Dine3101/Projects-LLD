package code.lld.atm.state;

import code.lld.atm.Account;
import code.lld.atm.CardHolder;
import code.lld.atm.Cash;
import code.lld.atm.Machine;

import java.util.Map;

public class IdleState implements State{
    private static final State instance=new IdleState();
    private IdleState(){}
    public static State getInstance(){
        return instance;
    }

    @Override
    public void performOperation() throws Exception {
        if(isCardInserted()){
            Machine.setState(CardAcceptanceState.getInstance());
        }
    }

    @Override
    public boolean isCardInserted() throws Exception {
        return CardHolder.isCardInserted();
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
    public void withDrawAmount(long amount,long balance, Map<Cash,Long> cashCountMap) throws Exception {
        throw new Exception();
    }

    @Override
    public void collectCash() throws Exception {
        throw new Exception();
    }
}
