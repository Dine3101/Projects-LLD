package code.lld.atm;

import java.util.Scanner;

public class CardHolder {

    public static boolean isCardInserted(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("###########################");
        System.out.println("Insert card!");
        char flag;
        do{
            flag='n';
            System.out.print("If card is inserted, enter (y):");
            if(scanner.hasNext()){
                flag=scanner.nextLine().charAt(0);
            }
        }while(flag!='y');
        System.out.println("Card is inserted");
        System.out.println("###########################");
        return true;
    }

    public static long getCardId(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("###########################");
        System.out.print("Enter card id:");
        long id=-1;
        try{
            id=Long.parseLong(scanner.nextLine());
        }catch(NumberFormatException e){

        }
        System.out.println("###########################");
        return id;
    }

    public static void releaseCard(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("###########################");
        System.out.println("Take your card!");
        System.out.println("Press any key after removing the card!");
        scanner.nextLine();
        System.out.println("Card is removed");
        System.out.println("###########################");
    }

}
