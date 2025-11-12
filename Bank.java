public class Bank {
    double balance;

    public Bank(double balance){
        this.balance=balance;
    }
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println( amount+ " diposit avec succes");
        }else{
            System.out.println("svp entrer un montant positif ");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount<balance){
            balance-=amount;
            System.out.println("vous avez retire le montant:" + amount);
        }else if(amount>balance){
            System.out.println("yoooho vous avez pas d'argents suffisant");
        }else{
            System.out.println("entrer un montant valide");

        }
    }
    public void displayBalance() {
        System.out.println("Solde actuel : " + balance + " DH");
    }
    public static void main(String[] args) {
        Bank bankAccount=new Bank(5000);
        bankAccount.displayBalance();
        bankAccount.deposit(500.0);
        bankAccount.withdraw(200.0);
        bankAccount.displayBalance();
    }

}
