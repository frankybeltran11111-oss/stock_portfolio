/*
** Class Name: IFT210
** Author: Francisco Beltran
** Date Created: 02/05/2024
** Purpose: Final Course Project
*/

public class TransactionHistory
{
    // Private field
    private String ticker;
    private String transDate;
    private String transType;
    private double qty;
    private double costBasis;
    
    // created a default constructor
    public TransactionHistory() {
       ticker = "N/A";
       transDate = "N/A";
       transType = "N/A";
       qty = 0.0;
       costBasis = 0.0; 
    }
    
    public TransactionHistory(String ticker, String transDate, String transType, double qty, double costBasis) {
        this.ticker = ticker;
        this.transDate = transDate;
        this.transType = transType;
        this.qty = qty;
        this.costBasis = costBasis;
    }

    @Override
    public String toString()
    {
        return "TransactionHistory{" + "ticker=" + ticker + ", transDate=" + transDate + ", transType=" + transType + ", qty=" + qty + ", costBasis=" + costBasis + '}';
    }
    
    // getter and setters for every attribute
    public String getTicker() {
        return ticker;
    }
    
    public void setTicker() {
        this.ticker = ticker;
    }
    
    public String getTransDate() {
        return transDate;
    }
    
    public void setTransDate() {
        this.transDate = transDate;
    }
    
    public String getTransType() {
        return transType;
    }
    
    public void setTransType() {
        this.transType = transType;
    }
    
    public double getQty() {
        return qty;
    }
    
    public void setQty() {
        this.qty = qty;
    }
    
    public double getCostBasis() {
        return costBasis;
    }
    
    public void setCostBasis() {
        this.costBasis = costBasis;
    }
    
}

