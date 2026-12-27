// Performing basic arithematic operations

import java.util.Scanner;

public class practice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + ((double) a / b));
        

// Reprenting time in seconds into hr,minute and seconds
System.out.println("Enter Time in seconds to convert");
int time=sc.nextInt();
int hour=time/3600;
time=time%3600;
int minute=time/60;
time=time%60;
int sec=time;

System.out.println("Time is : "+hour+"h : "+minute+"m : "+sec+"s");



// Finding the  Time Period of Simple Pendulum
System.out.println("Enter the length of the pendulum");
double length= sc.nextDouble();
double g=9.8;
double Time=2*3.14*Math.sqrt(length/g);
System.out.println("The time period of the given pendulum is : " +Time);

// Implementing command line argunets    
System.out.println("First argument passed"  +args[0]);
System.out.println("Second argumnet passed" +args[1]);
int a1=Integer.parseInt(args[0]);
int a2=Integer.parseInt(args[1]);
int c=a1+a2;
System.out.println("Sum of a1 and a2 is :" +c);

// Calculating Employees DA,HRA,PF, NET PAY AND GROSS PAY
System.out.println(" Calculating Employees DA,HRA,PF, NET PAY AND GROSS PAY");
System.out.println("Enter your basic pay");
double basicPay=sc.nextDouble();
double DA=(30*basicPay)/100;
double HRA=(15*basicPay)/100;
double PF=(12.5*basicPay)/100;
double grossPay=basicPay+DA+HRA;
double netPay=grossPay-PF;
System.out.println("Your basic pay is: " +basicPay);
System.out.println("Your DA pay is: " +DA);
System.out.println("Your HRA is: " +HRA);
System.out.println("Your PF is: " +PF);
System.out.println("Your Gross Payis: " +grossPay);
System.out.println("Your Net pay is: " +netPay);

// Calculating the  amount including gst and discount
System.out.println("Enter the printed price of the item");
double printedPrice=sc.nextDouble();
// Discount price given by the shopkeeper
double discountPrice=(10*printedPrice)/100;
// Remaing amount after discount
double remaining=printedPrice-discountPrice;
// Gst paid by the customer
double GST=(6*remaining)/100;
// Totall price paid by the  customer
double totalPrice=remaining+GST;
System.out.println("Printed price of the item : RS" +printedPrice);
System.out.println("Price of the item  after 10% discount is: RS" +discountPrice);
System.out.println("Remaining price of the item after discount : RS" +remaining);
System.out.println(" 6% GST  amount paid by the customer : RS" +GST);
System.out.println("Total price of the item paid by the customer after disocunt ang gst : RS" +totalPrice);


//Finding the compound  interset 
System.out.println("Enter the Principle amount");
double p=sc.nextDouble();
System.out.println("Enter rate of interest");
int r=sc.nextInt();
System.out.println("Enter the time");
int t=sc.nextInt();
 double I1=(p*r)/100;
double p2=p+I1;
double I2=(p2*r)/100;
double p3=p2+I2;
double I3=(p3*r)/100;
 double amount=p+I1+I2+I3;
System.out.println("Interest of 1st year " +I1);
System.out.println("Interest of 2nd year " +I2);
System.out.println("Amount after 3rd year " +amount);

sc.close();



}

}


