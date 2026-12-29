import java.util.Scanner;
public class ATM{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int amount=50000;

System.out.println("Press 1 to signup\n Press 2 to withdraw\n Press 3 to deposit\n Press 4 to checkbalance");
System.out.println("Enter your choice");
int choice=sc.nextInt();
switch(choice){
case 1:
System.out.println("Welcome to ATM machine");
sc.nextLine();
System.out.println("Enter your username");
String userName=sc.nextLine();
System.out.println("Enter your passward");
String passward=sc.nextLine();
if(userName.equals("Chandrima123") && passward.equals("Rima6454")){
System.out.println("You are authorised");}
else{
System.out.println("Invalid user");}
break;
case 2:
System.out.println("Enter the amount to withdraw");
int withdrawAmount=sc.nextInt();
if(withdrawAmount>amount){
System.out.println("Insufficient balance");
}
else{
amount=amount-withdrawAmount;
System.out.println("Withdrawn done succesfully");
System.out.println(" Updated Amount is " + amount);
}
break;
case 3:
System.out.println("Enter amount to deposit");
int depositAmount=sc.nextInt();
amount=amount+depositAmount;
System.out.println("Amount deposited successfully");
System.out.println(" Updated Amount is " + amount);
break;
case 4:
System.out.println("Available balance: " +amount);
break;
default:
 System.out.println("Enter valid number");
}}

}
