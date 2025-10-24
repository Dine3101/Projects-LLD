package code.lld.atm;

import java.util.Map;

public class CashDispenser {

    public static void dispenseCash(Map<Cash,Long> cashCountMap){
        System.out.println("#################################");
        System.out.println("Collect the cash!");
        for(Map.Entry<Cash,Long> cashCountPair:cashCountMap.entrySet()){
            System.out.println(cashCountPair.getKey()+" : "+cashCountPair.getValue()+" notes");
        }
        System.out.println("#################################");
    }

}
