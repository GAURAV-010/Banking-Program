
//A SMALL PROJECT --> BANKING PROGRAM


import java.util.Scanner;
public class Main{
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args){
        double balance = 0;
        boolean isrunning = true;
        int choice;
        while(isrunning) {
            System.out.println("----------------");
            System.out.println("| BANK PROGRAM |");
            System.out.println("----------------");
            System.out.println();
            System.out.println("1. CHECK BALANCE");
            System.out.println("2. DEPOSIT MONEY");
            System.out.println("3. WITHDRAW MONEY");
            System.out.println("4. EXIT >.<");
            System.out.print("ENTER YOUR CHOICE : ");
            choice = scan.nextInt();
            switch (choice){
                case 1 ->{
                    System.out.println();
                    System.out.print("YOUR CURRENT BALANCE -> ");
                    showbalance(balance);
                    System.out.println();
                }
                case 2 -> {
                    System.out.println();
                    balance += deposit();
                    System.out.println();
                }
                case 3 ->{
                    System.out.println();
                    balance -= withdraw(balance);
                    System.out.println();
                }
                case 4 -> isrunning = false;
                default ->{
                    System.out.println();
                    System.out.println("INVALID CHOICE");
                    System.out.println();
                }

            }
        }
    }
    static void  showbalance(double balance){
        System.out.printf("$%.2f\n",balance);
    }
    static double deposit(){
        System.out.print("ENTER THE AMOUNT YOU WANT TO DEPOSIT -> ");
        double amount = scan.nextDouble();
        if(amount<0){
            System.out.println("AMOUNT CANT BE NEGATIVE");
        }else{
            System.out.println(" AMOUNT DEPOSITED --> "+amount);
        }
        return amount ;
    }
    static double withdraw(double balance){
        System.out.print("ENTER THE AMOUNT YOU WANT TO WITHDRAW : ");
        double amount = scan.nextDouble();
        if(amount>balance){
            System.out.println("INSUFFICIENT FUND ");
            return 0;
        }else if(amount<0){
            System.out.println("AMOUNT CANT BE NEGATIVE ");
            return 0;
        }
        return amount;
    }
}