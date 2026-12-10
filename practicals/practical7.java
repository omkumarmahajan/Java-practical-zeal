import java.util.Scanner; 
interface BillCalculator{ 
    public double CalculateBill(int unit); 
}; 
class DomesticCustomer implements BillCalculator{
     public double CalculateBill(int unit)
     { if(unit <= 100) 
        { 
            return unit*2; 
        }else if(unit <= 200)
            {
                 return ((100*2)+(unit-100)*3); 
                } else
                    { 
                        return((100*2)+(100*3)+(unit-200)*5);
                     }
                     }
                     }; 
  class CommercialCustomer implements BillCalculator
 { public double CalculateBill(int unit)
  { 
        if(unit <= 100) {
                return unit*4; 
              }else if(unit <= 200){
                  return ((100*4)+(unit-100)*6); 
                  } else{
                       return((100*4)+(100*6)+(unit-200)*8); 
                      } 
                  }  
              };
           public class practical7 
           { 
             public static void main(String[] args)
               {
                  Scanner sc = new Scanner(System.in);
                   try{ System.out.println("Enter the Customer Type");
                    System.out.println("1 : Domestic Customer");
                     System.out.println("2 : Comercial Customer");
     int choice = sc.nextInt(); 
     System.out.println("Enter the Electricity Unit");
      int unit = sc.nextInt(); 
      BillCalculator customer; 
      if(choice == 1)
        { 
             customer = new DomesticCustomer(); 
    }else if(choice == 2)
       {
         customer = new CommercialCustomer(); 
 }else { 
    throw new IllegalArgumentException("Invalid Choice");
}   
if(unit <0)
  {
   throw new IllegalArgumentException("Unit cannot be negative");
     }
  double bill = customer.CalculateBill(unit); 
  System.out.println("Electytricity bill : "+ bill);
 } catch(IllegalArgumentException e)
 { System.out.println("Error" + e.getMessage()); 

 } 
 sc.close(); 
}
 } 