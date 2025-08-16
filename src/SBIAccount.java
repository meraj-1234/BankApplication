import java.util.UUID;

public class SBIAccount implements BankInterface {
    private String name;
    private String Accnumber;
    private double balance;
    private String password;

    final double rateOfIntrest=7.1;
    public SBIAccount(){

    }

    public SBIAccount(String name ,double balance , String password) {
        this.name = name;
        this.Accnumber=String.valueOf(UUID.randomUUID());
        this.balance=balance;
        this.password=password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAccnumber() {
        return Accnumber;
    }

    public void setAccnumber(String accnumber) {
        Accnumber = accnumber;
    }

    @Override
    public String fetchBalance(String password) {
        if(this.password.equals(password)){
            return "Current Balance is : " + this.balance;
        }else{
            return "Incorrect Password! ";
        }
    }

    @Override
    public double addMoney(double amount) {
        this.balance+=amount;
        return this.balance;
    }
    @Override
    public String withdraw(String password, double amount) {
        if(this.password.equals(password)){
            if(this.balance>=amount){
                this.balance-=amount;
                return "Money has been withdrawn . Remaining balance is : "+this.balance;
            }else{
                return " Insufficient balance";
            }
        }else{
            return "Incorrect Password";
        }
    }

    @Override
    public String changePassword( String oldPassword , String newPassword) {
        if(this.password.equals(oldPassword)){
            this.password=newPassword;
            return "Password has been changed successfully";
        }else{
            return "Incorrect Password";
        }
    }

    @Override
    public double calculateIntrest( double years) {
        return (this.balance*rateOfIntrest*years)/100;
    }
}


