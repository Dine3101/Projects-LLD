package code.lld.atm;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class Bank {

    private final static Map<Long,Account> accountMap;

    static {
        accountMap=new HashMap<>();
    }

    public static Account getAccount(long id){
        if(accountMap.containsKey(id)==false) return null;
        return accountMap.get(id);
    }
    public static void init(){
        accountMap.put(1001L,new Account(1001,0,1234));
        accountMap.put(1002L,new Account(1002,0,9876));
        accountMap.put(1003L,new Account(1003,0,3101));
    }


}
