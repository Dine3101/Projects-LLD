package code.lld.atm.cashwithdrawer;

import code.lld.atm.Bank;
import code.lld.atm.Cash;
import code.lld.atm.Machine;

import java.util.Map;

public class ThousandRupeeCashWithDrawer extends CashWithDrawer{
    public ThousandRupeeCashWithDrawer(CashWithDrawer nextCashWithDrawer) {
        super(nextCashWithDrawer);
    }

    @Override
    public long deduceAmount(long amount, Map<Cash,Long> cashCountMap){

        long requiredCount=amount/1000;
        long balance=amount%1000;
        long currentCount= Machine.getCashCounter().get(Cash.ThousandRupee);

        if(requiredCount<=currentCount){

            Machine.getCashCounter().put(Cash.ThousandRupee,currentCount-requiredCount);
            cashCountMap.put(Cash.ThousandRupee,requiredCount);

        }else{

            Machine.getCashCounter().put(Cash.ThousandRupee,0L);
            cashCountMap.put(Cash.ThousandRupee,currentCount);
            balance+=1000*(requiredCount-currentCount);

        }
        return super.deduceAmount(balance,cashCountMap);
    }
}
