package code.lld.atm.cashwithdrawer;

import code.lld.atm.Cash;

import java.util.Map;

public abstract class CashWithDrawer {

    private CashWithDrawer nextCashWithDrawer;
    public CashWithDrawer(CashWithDrawer nextCashWithDrawer){
        this.nextCashWithDrawer=nextCashWithDrawer;
    }

    public long deduceAmount(long balance, Map<Cash,Long> cashCountMap){

        if(balance==0){
            System.out.println("Amount Withdrawn!");
        }
        else if (nextCashWithDrawer==null){
            System.out.println("Insufficient funds in machine!");
        }else{
            return nextCashWithDrawer.deduceAmount(balance,cashCountMap);
        }
        return balance;
    }
}
