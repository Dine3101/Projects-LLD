package code.lld.atm.state;

import code.lld.atm.*;
import code.lld.atm.cashwithdrawer.CashWithDrawer;

import java.util.Map;
import java.util.Scanner;

public class CardAcceptanceState implements State{
    private static final State instance=new CardAcceptanceState();
    private CardAcceptanceState(){}
    public static State getInstance(){
        return instance;
    }
    @Override
    public void performOperation() throws Exception {
        long id= CardHolder.getCardId();
        Account account= Bank.getAccount(id);
        if(account==null){
            Machine.setState(CardReleaseState.getInstance());
            System.out.println("Invalid card id!");
            return;
        }
        if(!validateCard(account)){
            Machine.setState(CardReleaseState.getInstance());
            System.out.println("Incorrect PIN!");
            return;
        }
        Machine.setAccount(account);
        int optionId=displayOptions();
        switch(optionId){
            case 1:{
                Machine.setState(CashWithDrawState.getInstance());
                return;
            }
            case 2:{
                Machine.setState(CashDepositState.getInstance());
                return;
            }
            case 3:{
                Machine.setState(CheckBalanceState.getInstance());
                return;
            }
            default:{
                System.out.println("Invalid option!");
                Machine.setState(CardReleaseState.getInstance());
            }
        }
    }

    @Override
    public boolean isCardInserted() throws Exception {
        throw new Exception();
    }

    @Override
    public boolean validateCard(Account account) throws Exception {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter four digit PIN:");
        if(scanner.hasNextInt()){
            int pin=scanner.nextInt();
            if(account.getPin()==pin) return true;
        }
        return false;
    }

    @Override
    public int displayOptions() throws Exception {
        Scanner scanner=new Scanner(System.in);
        int optionId=-1;
        while(true) {
            System.out.println("Choose the function:");
            System.out.println("1.CashWithDraw\n2.CashDeposit\n3.CheckBalance");
            System.out.print("Enter option:");
            if(scanner.hasNextInt()){
                optionId=scanner.nextInt();
                break;
            }
        }
        return optionId;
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
