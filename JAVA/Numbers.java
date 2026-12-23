import java.util.Scanner;
public class Numbers{
public static void main (String[] args){
Scanner sc=new Scanner(System.in);
// Swapping of two numbers
System.out.println("Enter the value  of first number");
int firstNumber=sc.nextInt();
System.out.println("Enter the value of second number");
int secondNumber=sc.nextInt();

System.out.println("Value of  first number and second number before swapping: " +firstNumber+ (" ")+secondNumber);
int temp=firstNumber;
firstNumber=secondNumber;
secondNumber=temp;
System.out.println("Value of  the first number and second nummber after swapping: " +firstNumber+ (" ") +secondNumber);
sc.close();}}
