package code.lld.atm.state;

import code.lld.atm.Account;
import code.lld.atm.Cash;
import code.lld.atm.cashwithdrawer.CashWithDrawer;

import java.util.Map;

public interface State {
    public void performOperation() throws Exception;
    public boolean isCardInserted() throws Exception;
    public boolean validateCard(Account account) throws Exception;
    public int displayOptions() throws Exception;
    public void removeCard() throws Exception;
    public long getWithDrawalAmount() throws Exception;
    public long getBalance() throws Exception;
    public void withDrawAmount(long amount,long balance, Map<Cash,Long> cashCountMap) throws Exception;
    public void collectCash() throws Exception;

}
