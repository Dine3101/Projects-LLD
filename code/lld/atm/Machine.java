package code.lld.atm;


import code.lld.atm.cashwithdrawer.CashWithDrawer;
import code.lld.atm.cashwithdrawer.FiveHundredRupeeCashWithDrawer;
import code.lld.atm.cashwithdrawer.HundredRupeeCashWithDrawer;
import code.lld.atm.cashwithdrawer.ThousandRupeeCashWithDrawer;
import code.lld.atm.state.IdleState;
import code.lld.atm.state.State;

import java.util.EnumMap;
import java.util.Map;

public class Machine{

  private static State state;
  private static Account account;
  private static CashWithDrawer cashWithDrawer;
  private static Map<Cash,Long> cashCounter;
  public static void setState(State currentState){
    state=currentState;
  }
  public static State getState(){
    return state;
  }
  public static void setAccount(Account currentAccount){
    account=currentAccount;
  }
  public static Account getAccount(){
    return account;
  }
  public static CashWithDrawer getCashWithDrawer() {
    return cashWithDrawer;
  }

  public static Map<Cash, Long> getCashCounter() {
    return cashCounter;
  }

  public static void main(String[] args){

    Bank.init();
    cashCounter=new EnumMap<>(Cash.class);
    for(Cash cash:Cash.values()){
      cashCounter.put(cash,0L);
    }
    cashWithDrawer=new ThousandRupeeCashWithDrawer(new FiveHundredRupeeCashWithDrawer(new HundredRupeeCashWithDrawer(null)));
    setState(IdleState.getInstance());
    while(true){
      try {
        state.performOperation();
      }catch (Exception e){
        System.out.println("Invalid Operation!!!");
      }
    }
  }
}
