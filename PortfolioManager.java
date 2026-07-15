/*
** Class Name: IFT210
** Author: Francisco Beltran
** Date Created: 02/05/2024
** Purpose: Final Course Project
*/

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class PortfolioManager
{
    // Class level for objects
    private static ArrayList<TransactionHistory> portfolioList = new ArrayList<TransactionHistory>();
    private static Scanner scnr = new Scanner(System.in);
    private static double cash = 0.0;

    public static void main(String[] args)
    {
        // TODO code application logic here
        int choice;
        
        do
        {
            // Displays the menu and gets the user input
            System.out.println("Francisco Beltran Brokerage Account");
            System.out.println();
            System.out.println("0: Exit");
            System.out.println("1: Deposit Cash");
            System.out.println("2: Withdraw Cash");
            System.out.println("3: Buy Stock");
            System.out.println("4: Sell Stock");
            System.out.println("5: Display Transaction History");
            System.out.println("6: Display Portfolio");
            System.out.println();
            
            try
            {
                System.out.print("Enter option (0 to 6): ");
                choice = scnr.nextInt();
            }
            catch (Exception ex)
            {
                scnr.nextLine();
                System.out.println();
                System.out.println("Error: Please enter numbers only. Do not use text or symbols.");
                System.out.print("Press enter to continue:");
                scnr.nextLine();
                choice = -1;
                System.out.println();
                continue;
            }
            
        
        
        // Possible cases depending of the user's choice
        switch (choice)
        {
            case 0:
                System.out.println("\nGoodbye, have a good day!");
                break;
            case 1:
                depositCash();
                break;
            case 2:
                withdrawCash();
                break;
            case 3:
                buyStock();
                break;
            case 4:
                sellStock();
                break;
            case 5:
                displayTransactionHistory();
                break;
            case 6:
                displayPortfolio();
                break;
        }

        }
        
        // Program ends when user enters 0
        while (choice!= 0);
    }
       
    // Method that contains the logic of depositing cash
    private static void depositCash()
    {
        System.out.print("Enter date of deposit: ");
        String date = scnr.next();
        
        System.out.print("Enter deposit amount: ");
        double amount = scnr.nextDouble();

        cash += amount;
        TransactionHistory lineItem = new TransactionHistory("CASH", date, "DEPOSIT", amount, 1.0);
        portfolioList.add(lineItem);
        
        System.out.println();
    }
    
    // Method that contains the logic of withdrawing cash 
    private static void withdrawCash()
    {
        System.out.print("Enter date of withdraw: ");
        String date = scnr.next();
        
        System.out.print("Enter withdraw amount: ");
        double amount = scnr.nextDouble();

        cash -= amount;
        TransactionHistory lineItem = new TransactionHistory("CASH", date, "WITHDRAW", amount * -1, 1.0);
        portfolioList.add(lineItem);
        
        System.out.println();
    }
    
    // Method that contains the logic of buying stock
    private static void buyStock()
    {
        System.out.print("Enter date of stock purchase: ");
        String date = scnr.next();
        
        System.out.print("Enter stock ticker: ");
        String ticker = scnr.next();
        ticker = ticker.toUpperCase();
        
        System.out.print("Enter stock quantity: ");
        double quantity = scnr.nextDouble();
        
        System.out.print("Enter stock cost (basis): ");
        double cost = scnr.nextDouble();
        
        double totalCost = quantity * cost;
        if (totalCost > cash)
        {
            System.out.println("\nError. You do not have enough cash for that purchase.");
            System.out.println();
        }
        else
        {
            portfolioList.add(new TransactionHistory(ticker, date, "BUY", quantity, cost));
            cash -= totalCost;
            portfolioList.add(new TransactionHistory("CASH", date, "WITHDRAW", totalCost * -1, 1.0));
        }
        
        System.out.println();
        
    }
    
    // Method that contains the logic of selling stocks
    private static void sellStock()
    {
        System.out.print("Enter date of stock sell: ");
        String date = scnr.next();
        
        System.out.print("Enter stock ticker: ");
        String ticker = scnr.next();
        ticker = ticker.toUpperCase();
        
        System.out.print("Enter stock sell quantity: ");
        double quantity = scnr.nextDouble();
        
        System.out.print("Enter stock sell cost (basis): ");
        double cost = scnr.nextDouble();
        
        double totalSale= quantity * cost;
        if (totalSale > cash)
        {
            System.out.println("\nError. You do not have enough cash for that purchase.");
            System.out.println();
        }
        else
        {
            portfolioList.add(new TransactionHistory(ticker, date, "SELL", quantity, cost));
            cash += totalSale;
            portfolioList.add(new TransactionHistory("CASH", date, "DEPOSIT", totalSale, 1.0));
        }
        
        System.out.println();
        
    }
    
    // Method that contains the logic of displaying the Transaction History
    private static void displayTransactionHistory() 
    {
        System.out.println();
        System.out.println("\t\tFrancisco Beltran Brokerage Account");
        System.out.println("\t\t===================================");
        System.out.println();
        System.out.printf("%-16s%-10s%10s%15s     %s%n", "Date", "Ticker", "Quantity", "Cost Basis", "Trans Type");
        System.out.println("==================================================================");
        
        for (TransactionHistory record : portfolioList)
        {
            String costBasis = String.format("$%.2f", record.getCostBasis());
            System.out.printf("%-16s%-10s%10.0f%15s     %s%n", record.getTransDate(), record.getTicker(), 
                    record.getQty(), costBasis, record.getTransType());
        }
        
        System.out.println();
    }
    
    // Method that contains the logic of displaying the Portfolio
    private static void displayPortfolio()
    {
        System.out.println();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
        System.out.println("Portfolio as of: " + dtf.format(LocalDateTime.now()));
        System.out.println("====================================");
        System.out.println();
        System.out.printf("%-8s%s%n", "Ticker", "Quantity");
        System.out.println("================");
        
        System.out.printf("%-8s%.2f%n", "CASH", cash);
        
        ArrayList<String> stocks = new ArrayList<String>();
        for (TransactionHistory record : portfolioList)
        {
            if (record.getTicker().equals("CASH")) 
            {
                continue;
            }
                
            if (stocks.contains(record.getTicker()) == false)
            {
                stocks.add(record.getTicker());
            }
                
        }
        
        for (String stock : stocks)
        {
            double total = 0.0;
            
            for (TransactionHistory record : portfolioList)
            {
                if (record.getTicker().equals(stock))
                {
                    if (record.getTransType().equals("BUY"))
                    {
                        total += record.getQty();
                    }
                    else
                    {
                        total -= record.getQty();
                    }
                }
            }
            
            if (total > 0.0)
            {
                System.out.printf("%-8s%.0f%n", stock, total);
            }
        }
        
        System.out.println();
            
    }
         

    
}



