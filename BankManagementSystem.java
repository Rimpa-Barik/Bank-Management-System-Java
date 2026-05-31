import java.util.Scanner;
import java.time.*;
interface createMethod{
    Scanner sc=new Scanner(System.in);
   void generatepass();
   void generateid();
   void display();
   void withdraw(double d,int i);
   void deposit(double d,int i);
}
class Account implements createMethod{
    String fname,mname,lname;
    int pass;
    double balance;
    LocalDate date;
    LocalTime time;
    int Id;
   Account(){
       System.out.println("Enter your first name: ");
       fname=sc.nextLine().trim();
       System.out.println("Enter your middle name: ");
       mname=sc.nextLine().trim();
       System.out.println("Enter your last name: ");
       lname=sc.nextLine().trim();
       System.out.println("Enter password(4 digits no.): ");
       pass=sc.nextInt();
       System.out.println("Enter your balance: ");
       while(true){
           try {
               balance = sc.nextDouble();
               if(balance<0 || balance <5000){
                   throw new InvalidBalanceException("Balance must be greater than or equal to 5000");
               }
               break;
           }
           catch(InvalidBalanceException bal){
               System.out.println(bal.getMessage());
           }
       }
       sc.nextLine();
       date=LocalDate.now();
       time=LocalTime.now();
       generateid();
   }
   public void generateid(){
        Id=(int)(Math.random()*9000)+1000;
   }
   public void display(){
       System.out.println("----Successfully created your account----");
       System.out.println("Check Your details");
       System.out.println("FULL NAME: "+ fname+" "+mname+" "+lname+" ");
       System.out.println("ID: "+ Id);
       System.out.println("DATE: "+ date);
       System.out.println("TIME: "+ time);
       System.out.println("BALANCE: "+ balance);
       System.out.println("PASSWORD: "+ "****");
   }
   public void displaybankbalance(){
       System.out.println("***** Check Your details *****");
       System.out.println("FULL NAME: "+ fname+" "+mname+" "+lname+" ");
       System.out.println("ID: "+ Id);
       System.out.println("DATE: "+ date);
       System.out.println("TIME: "+ time);
       System.out.println("PASSWORD: "+ "****");
       System.out.println("Balance: "+balance);
   }
   public void generatepass(){
       pass = ((int)(Math.random()*9000)+1000);
       System.out.println("Your password is successfully changed");
       System.out.println("New password: "+ pass);
   }
   public void withdraw(double amount,int id){
       if(amount>balance){
           System.out.println("Your amount is greater than your balance");
       }
       else{
           balance = balance - amount;
           System.out.println("Now balance is "+balance);
           System.out.println("***** Updated Details *****");
           displaybankbalance();
       }
   }
    public void deposit(double amount,int id){
       balance = balance + amount;
        System.out.println("Successfully deposited "+amount+" "+"to Your Id "+id);
        System.out.println("***** Updated Details *****");
        displaybankbalance();
    }
}
class User {
    static {
            System.out.println("========== Welcome to Our Bank Portal ==========");
            System.out.println("Please follow the instructions below:");
            System.out.println("1. Create an account before performing any operation.");
            System.out.println("2. Use your Account ID for banking operations.");
            System.out.println("================================================");
    }

    void menuoption() {
        System.out.println("****** choose one: ****** ");
        System.out.println("1. Create Account");
        System.out.println("2. Change password");
        System.out.println("3. Display Account");
        System.out.println("4. Withdraw");
        System.out.println("5. Deposit");
        System.out.println("6. Exit");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User u = new User();
       Account[] acc = new Account[4];
        int top=-1;
        while (true) {
            u.menuoption();
            int choice;
            while (true) {
                try {
                    choice = sc.nextInt();
                    if (choice < 1 || choice > 6) {
                        throw new InvalidationException("Invalid choice");
                    }
                    break;
                } catch (InvalidationException e) {
                    System.out.println(e.getMessage());
                    System.out.print("Enter again: ");
                }
            }
            switch (choice) {
                case 1: {
                    sc.nextLine();
                    try {
                        if (top >=3) {
                            throw new ArrayStoreException("Sorry you can't create more than 4 accounts");
                        }
                        top++;
                        acc[top] = new Account();
                        acc[top].display();
                        break;
                    } catch (ArrayStoreException a) {
                        System.out.println(a.getMessage());
                    }
                }
                break;
                case 2: {
                    sc.nextLine();
                    if(top==-1){
                        System.out.println("Please create account first....");
                    }
                    else{
                        System.out.println("Enter Id:  ");
                        int i;

                        while(true) {
                            try {
                                i = sc.nextInt();
                                int j;
                                for ( j = 0; j <= top; j++) {
                                    if (i == acc[j].Id) {
                                        acc[j].generatepass();
                                        break;
                                    }
                                }
                                   if(j>top){
                                       throw new InvalidIdException("Please enter correct Id:");
                                   }
                                   else{
                                       break;
                                   }
                            }
                            catch(InvalidIdException idd ){
                                System.out.println(idd.getMessage());
                                System.out.println("Enter again: ");
                            }
                        }
                    }
                    break;
                }
                case 3:{
                    sc.nextLine();
                    if(top==-1){
                        System.out.println("Please create account first");
                    }
                    else{
                        System.out.println("Enter Id: ");
                        int i;
                        while(true) {
                            try {
                                i = sc.nextInt();
                                int j;
                                for (j = 0; j <= top; j++) {
                                    if (i == acc[j].Id) {
                                        acc[j].display();
                                        break;
                                    }
                                }
                                if (j > top) {
                                    throw new InvalidIdException("Please enter correct Id:");
                                }
                                else{
                                    break;
                                }
                            }
                            catch(InvalidIdException id1 ){
                                System.out.println(id1.getMessage());
                                System.out.println("Enter again: ");
                            }
                        }
                    }
                    break;
                }
                case 4:{
                    if(top==-1){
                        System.out.println("Please create account first");
                    }
                    else{
                        System.out.println("Enter Id: ");
                        int i;
                        while(true) {
                            try {
                                i = sc.nextInt();
                                System.out.println("Enter amount to withdraw:");
                                double am=sc.nextDouble();
                                int j;
                                for (j = 0; j <= top; j++) {
                                    if (i == acc[j].Id) {
                                        acc[j].withdraw(am, i);
                                        break;
                                    }
                                }
                                if (j > top) {
                                    throw new InvalidIdException("Please enter correct Id:");
                                }
                                else{
                                    break;
                                }
                            }
                            catch(InvalidIdException id1 ){
                                System.out.println(id1.getMessage());
                                System.out.println("Enter again: ");
                            }
                        }
                    }
                    break;
                }
                case 5:{
                    sc.nextLine();

                    if(top==-1){
                        System.out.println("Please create account first");
                    }
                    else{
                        System.out.println("Enter Id: ");
                        int i;
                        while(true) {
                            try {
                                i = sc.nextInt();
                                System.out.println("Enter amount to deposit:");
                                double am=sc.nextDouble();
                                int j;
                                for (j = 0; j <= top; j++) {
                                    if (i == acc[j].Id) {
                                        acc[j].deposit(am, i);
                                        break;
                                    }
                                }
                                if (j > top) {
                                    throw new InvalidIdException("Please enter correct Id:");
                                }
                                else{
                                    break;
                                }
                            }
                            catch(InvalidIdException id1 ){
                                System.out.println(id1.getMessage());
                                System.out.println("Enter again: ");
                            }
                        }
                    }
                    break;
                }
                case 6:{
                    System.out.println("Exit");
                    return;
                }
            }
        }
    }
}

class InvalidationException extends RuntimeException {
     InvalidationException(String message){
        super(message);
    }
}
class InvalidIdException extends RuntimeException {
    InvalidIdException(String message){
        super(message);
    }
}
class InvalidBalanceException extends RuntimeException {
    InvalidBalanceException(String message){
        super(message);
    }
}