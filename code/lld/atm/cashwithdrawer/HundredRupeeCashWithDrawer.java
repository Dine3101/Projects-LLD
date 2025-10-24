package code.lld.atm.cashwithdrawer;

import code.lld.atm.Bank;
import code.lld.atm.Cash;
import code.lld.atm.Machine;

import java.util.Map;

public class HundredRupeeCashWithDrawer extends CashWithDrawer{
    public HundredRupeeCashWithDrawer(CashWithDrawer nextCashWithDrawer) {
        super(nextCashWithDrawer);
    }

    @Override
    public long deduceAmount(long amount, Map<Cash,Long> cashCountMap){

        long requiredCount=amount/100;
        long balance=amount%100;
        long currentCount=Machine.getCashCounter().get(Cash.HundredRupee);

        if(requiredCount<=currentCount){

            Machine.getCashCounter().put(Cash.HundredRupee,currentCount-requiredCount);
            cashCountMap.put(Cash.HundredRupee,requiredCount);

        }else{

            Machine.getCashCounter().put(Cash.HundredRupee,0L);
            cashCountMap.put(Cash.HundredRupee,currentCount);
            balance+=100*(requiredCount-currentCount);

        }
        return super.deduceAmount(balance,cashCountMap);
    }
}
