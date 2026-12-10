import java.util.Scanner;
class sharePurchase extends Thread {
    Scanner sc = new Scanner(System.in);
    static int shares = 10;
    String buyerName;
    int sharePurchased;

    sharePurchase(String buyerName, int sharePurchased){
        this.buyerName = buyerName;
        this.sharePurchased = sharePurchased;
    }

    synchronized void purchase(){
        System.out.println(buyerName + " Requested " + sharePurchased + " Shares");
        if(shares >= sharePurchased ){
            shares = shares-sharePurchased;
            System.out.println(buyerName + " alloted " + sharePurchased);
        }
        else if(shares >0 ){
            System.out.println("The Shares remaining : " + shares);
            System.out.println("1. Want to buy   " + shares );
            System.out.println("2. Dont want to buy ");
            int choice = sc.nextInt();
            if (choice == 1){
                System.out.println( buyerName + "  buy " + shares + " Shares");
                shares = 0;    
            }
            if (choice == 2){
                System.out.println("The Shares remaining : " + shares); 
            }
            
        }
    }

    public void run(){
        purchase();
    }
    
}

public class practical9{
    public static void main(String[] args ){
        sharePurchase b1 = new sharePurchase("B1",4);
        sharePurchase b2 = new sharePurchase("B2",5);
        sharePurchase b3 = new sharePurchase("B3",5);
        b1.start();
        b2.start();
        b3.start();
    }
}
