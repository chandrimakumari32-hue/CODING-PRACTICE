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
// Time in hour
int hour=time/3600;
time=time%3600;
//Time in minute
int minute=time/60;
time=time%60;
// Time in seconds
int sec=time;

System.out.println("Time is : "+hour+"h : "+minute+"m : "+sec+"s");



// Finding the  Time Period of Simple Pendulum
System.out.println("Enter the length of the pendulum");
double length= sc.nextDouble();
double g=9.8;
double Time=2*3.14*Math.sqrt(length/g);
System.out.println("The time period of the given pendulum is : " +Time);
sc.close();

    }

}
