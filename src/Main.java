
import java.util.*;
public class Main {
    public static void main(String[] args) {

    Scanner sc=new Scanner(System.in);
    // Create First HDFC account
    HDFCAccount HDFCaccount1= new HDFCAccount("Meraj",10000,"meraj123");
    System.out.println("Congrats! "+HDFCaccount1.getName()+" Your Account gas been Created with account number "
    +HDFCaccount1.getAccnumber());

        // Create Second HDFC account
    HDFCAccount HDFCaccount2= new HDFCAccount("Yusuf",20000,"yusuf123");
    System.out.println("Congrats! "+HDFCaccount2.getName()+" Your Account gas been Created with account number "
            +HDFCaccount2.getAccnumber());
     //Add money to account1
        System.out.println("Money has been added. New balance is : "+HDFCaccount1.addMoney(10000));
        //withdrawMoney
        System.out.println(HDFCaccount1.withdraw("sdnjf",100));
        System.out.println(HDFCaccount1.withdraw("meraj123",1000));

        //fetch balance
        System.out.println(HDFCaccount1.fetchBalance("m123"));
        System.out.println(HDFCaccount1.fetchBalance("meraj123"));

        // change password for account1
        System.out.println(HDFCaccount1.changePassword("meraj123","123meraj"));

        //fetch balance after creating new password
        System.out.println(HDFCaccount1.fetchBalance("m123"));
        System.out.println(HDFCaccount1.fetchBalance("123meraj"));

        //calculate rateofIntrest
        System.out.println("Enter the number of year to calculate intrest");
        int yearsFORHDFC=sc.nextInt();
        System.out.println("Intrest for "+yearsFORHDFC+"years is : "+HDFCaccount1.calculateIntrest(yearsFORHDFC));




        //creatw first SBI account
        SBIAccount SBIaccount1= new SBIAccount("Meraj",2000,"meraj123");
        System.out.println("Congrats! "+SBIaccount1.getName()+" Your Account gas been Created with account number "
                +SBIaccount1.getAccnumber());

        // Create Second SBI account
        SBIAccount SBIaccount2= new SBIAccount("Yusuf",2000,"yusuf123");
        System.out.println("Congrats! "+SBIaccount2.getName()+" Your Account gas been Created with account number "
                +SBIaccount2.getAccnumber());
        //Add money to account1
        System.out.println("Money has been added. New balance is : "+SBIaccount1.addMoney(10000));
        //withdrawMoney
        System.out.println(SBIaccount1.withdraw("sdnjf",100));
        System.out.println(SBIaccount1.withdraw("meraj123",1000));

        //fetch balance
        System.out.println(SBIaccount1.fetchBalance("m123"));
        System.out.println(SBIaccount1.fetchBalance("meraj123"));

        // change password for account1
        System.out.println(SBIaccount1.changePassword("meraj123","123meraj"));

        //fetch balance after creating new password
        System.out.println(SBIaccount1.fetchBalance("m123"));
        System.out.println(SBIaccount1.fetchBalance("123meraj"));

        //calculate rateofIntrest
        System.out.println("Enter the number of year to calculate intrest");
        int yearsFORSBI=sc.nextInt();
        System.out.println("Intrest for "+yearsFORSBI+"years is : "+SBIaccount1.calculateIntrest(yearsFORSBI));

    }
}