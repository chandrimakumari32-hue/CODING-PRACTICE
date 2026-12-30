// Calculator program
import java.util.Scanner;
class CalculatorLogic{
    public double add(double a,double b){
        return a+b;
    }
    public double substract(double a, double b){
        return a-b;
    }
    public double multiply(double a, double b){
        return a*b;
    }
    public double division(double a , double b){
        if (b == 0) {
            System.out.println("Cannot divide by zero");
             return 0;}
        else
            return a/b;
    }
    public double percentage(double a){
          return a/100;
    }
}

public class calculator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        CalculatorLogic cl=new CalculatorLogic();
        char choice;
        double a=0;
        double b=0;
       do{ 
          double result=0;
          System.out.println("Press + for add\nPress - for substraction\nPress * for multiplication\nPress % for percentage\nPress / for division\nPress E for exit");
        System.out.println("Enter your choice");
         choice=sc.next().charAt(0);
         if (choice != '+' && choice != '-' && choice != '*' &&
            choice != '/' && choice != '%' && choice != 'E') {

          System.out.println("Invalid operation! Try again.");
            continue;
                         }
         if (choice != '%' && choice != 'E'){
         System.out.println("Enter the first number");
           a =sc.nextDouble();
        
        System.out.println("Enter the second number");
            b=sc.nextDouble();}
        else if(choice=='%'){
            System.out.println("Enter the  number");
             a =sc.nextDouble();}
        else{
            System.out.println("Calculator is closed");
            break;
        }
        

        switch(choice){
            case '+':
                result=cl.add(a,b);
                break;
            case '-':
                result=cl.substract(a,b);
                break;
            case '*':
                result=cl.multiply(a,b);
                break;
            case '/':
                result=cl.division(a, b);
                break;
            case '%':
                result=cl.percentage(a);
                break;
                
            default:
                System.out.println("Enter valid  operation");

        }
        System.out.println("Result : " +result);}
        while(choice!='E');
        sc.close();
        }
        }
        


    
