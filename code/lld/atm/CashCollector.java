package code.lld.atm;

import java.util.Map;
import java.util.EnumMap;
import java.util.Scanner;

public class CashCollector{

    public static Map<Cash,Long> collectCash(){

        Scanner scanner=new Scanner(System.in);
        Map<Cash,Long> cashCountMap=new EnumMap<>(Cash.class);
        System.out.println("######################################");
        System.out.println("Collecting Cash...");


        do{

          System.out.println("Acceptable Cash types:");
          for(Cash cash:Cash.values()){
            System.out.println(cash);
          }
          System.out.println("0.Exit");
          System.out.print("choose the type of cash:");
          try{
              int operationId=Integer.parseInt(scanner.nextLine());
              if(operationId==0){
                  break;
              }
              Cash cash=Cash.id(operationId);
              if(cash==null){
                  System.out.println("Enter valid option for the choice of cash!");
                  continue;
              }
              System.out.print("enter the no.of cash notes:");
              long count=Long.parseLong(scanner.nextLine());
              cashCountMap.put(cash,cashCountMap.getOrDefault(cash,0L)+count);
          }catch(NumberFormatException e){
              System.out.println("enter the correct number!");
          }

        }while(true);
        System.out.println("######################################");
        return cashCountMap;
    }

}
