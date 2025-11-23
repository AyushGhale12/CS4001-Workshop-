import java.util.Scanner;
public class RickShawFare{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        final double basePrice = 200.00d;
        final double nightFare = 100.00;
        
    
        System.out.println("Enter the distance in kilometer");
        double kilo = scanner.nextDouble();
        System.out.println("Enter the time in Minute");
        double min = scanner.nextDouble();
        
        double totalPrice = kilo*min*basePrice;
        
        System.out.println("Are you a Local?");
        String confirm1 = scanner.next();
        char charConfirm1 = confirm1.charAt(0);    
        System.out.println("Are you a traveling at night?");
        String confirm2 = scanner.next();
        char charConfirm2 = confirm2.charAt(0);
        
        totalPrice = (charConfirm1=='Y'||charConfirm1=='y')?(totalPrice*0.9):(totalPrice);
        totalPrice = (charConfirm2=='Y'||charConfirm2=='y')?(totalPrice+nightFare):(totalPrice);
       
        
        System.out.println("The total payment fot RickShaw is :"+totalPrice);
        
        scanner.close();
        
    }
    
}
