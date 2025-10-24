package code.lld.atm.cashwithdrawer;

import code.lld.atm.Bank;
import code.lld.atm.Cash;
import code.lld.atm.Machine;

import java.util.Map;

public class FiveHundredRupeeCashWithDrawer extends CashWithDrawer{
    public FiveHundredRupeeCashWithDrawer(CashWithDrawer nextCashWithDrawer) {
        super(nextCashWithDrawer);
    }

    @Override
    public long deduceAmount(long amount, Map<Cash,Long> cashCountMap){

        long requiredCount=amount/500;
        long balance=amount%500;
        long currentCount=Machine.getCashCounter().get(Cash.FiveHundredRupee);

        if(requiredCount<=currentCount){

            Machine.getCashCounter().put(Cash.FiveHundredRupee,currentCount-requiredCount);
            cashCountMap.put(Cash.FiveHundredRupee,requiredCount);

        }else{

            Machine.getCashCounter().put(Cash.FiveHundredRupee,0L);
            cashCountMap.put(Cash.FiveHundredRupee,currentCount);
            balance+=500*(requiredCount-currentCount);

        }
        return super.deduceAmount(balance,cashCountMap);
    }
}
