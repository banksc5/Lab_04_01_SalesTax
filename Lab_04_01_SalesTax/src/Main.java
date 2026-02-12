//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int Price = 30;
        double SalesTax = .05;

        double SalesTaxTotal = Price * SalesTax;
        double FinalPrice = SalesTaxTotal + Price;
        System.out.println("the Total Sales Tax is $" + SalesTaxTotal);
        System.out.println("the Total Price is $" + FinalPrice);



        }
    }