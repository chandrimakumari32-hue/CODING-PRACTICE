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


//  CHECKING PALLINDROME
System.out.println("Enter the number");
int number=sc.nextInt();
int originalNumber=number;
int rev=0;
while(number!=0){
int rem=number%10;
rev =(rev*10)+rem;
number=number/10;}
if(rev==originalNumber){
System.out.println("The given number is number");}
else{
System.out.println("The  given number is not pallindrome");}

sc.close();}}
