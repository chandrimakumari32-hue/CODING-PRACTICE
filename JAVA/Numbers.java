import java.util.Scanner;
public class Numbers{
public static void main (String[] args){
Scanner sc=new Scanner(System.in);
// Swapping of two numbers
System.out.println("Swapping of two numbers using 3rd variable ");
System.out.println("Enter the value  of first number");
int firstNumber=sc.nextInt();
System.out.println("Enter the value of second number");
int secondNumber=sc.nextInt();

System.out.println("Value of  first number and second number before swapping: " +firstNumber+ (" ")+secondNumber);
int temp=firstNumber;
firstNumber=secondNumber;
secondNumber=temp;
System.out.println("Value of  the first number and second nummber after swapping: " +firstNumber+ (" ") +secondNumber);
// Swapping of two numbers without using third variable
System.out.println("Swapping of two numbers witthout using 3rd variable ");
System.out.println("Enter the value of 1st number");
int  num1=sc.nextInt();
System.out.println("Enter the valur of 2nd  number");
int  num2=sc.nextInt();
System.out.println("Numbers before Swapping" +num1+ (" ") +num2);
num1=num1+num2;
num2=num1-num2;
num1=num1-num2;
System.out.println("Numbers after swapping " +num1+ (" ") +num2);

//  CHECKING PALLINDROME
System.out.println("Checking whether thr number is pallindroe or not");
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

// Finding the factorial using for loop;
System.out.println("Enter the number to find the factorial");
int n=sc.nextInt();
long fact=1;
for(int i=1;i<=n;i++){
fact=fact*i;}
System.out.println("Fcatorial of " +n+ "=" +fact);

sc.close();}}
