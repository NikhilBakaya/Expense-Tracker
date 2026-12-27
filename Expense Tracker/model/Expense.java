package model;

public class Expense {
    public int id;
    public int user_id;
    public int category_id;
    public String category_name;
    public double amount;
    public String description;
    public String expense_date;
    
    public Expense(int id, int user_id, int cat_id, String cat_name, 
                   double amount, String desc, String date) {
        this.id = id;
        this.user_id = user_id;
        this.category_id = cat_id;
        this.category_name = cat_name;
        this.amount = amount;
        this.description = desc;
        this.expense_date = date;
    }
}