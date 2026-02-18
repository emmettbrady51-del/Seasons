import java.util.Scanner;
public class Seasons{
    public static void main(String[]args){
        Scanner stringer = new Scanner(System.in);
        String Month_Day = stringer.nextLine();
        int num = Month_Day.indexOf(' ');
        String Month = Month_Day.substring(0,num);
        int num2 = Month_Day.length();
        int Day_= Integer.parseInt(Month_Day.substring(num,num2));
        System.out.print(Month);

        if(Month.equals("January")){
            System.out.print("winter");

        }
        if(Month.equals("February")){
            System.out.print("winter");
        }
        if(Month.equals("March")){
            if(Day_<=19){
            System.out.print("winter");}else{
                System.out.print("Spring");
            }
        }
        if(Month.equals("April")){
            System.out.print("Spring");
        }
        if(Month.equals("May")){
            System.out.print("Spring");
        }
        if(Month.equals("June")){
            if(Day_<=20){
            System.out.print("Spring");}else{
                System.out.print("summer");
            }
            
        }
        if(Month.equals("July")){
            System.out.print("summer");
        }
        if(Month.equals("August")){
            System.out.print("summer");
        }
         if(Month.equals("September")){
             if(Day_<=21){
            System.out.print("summer");}else{
                System.out.print("autumn");
            }
        }
        if(Month.equals("October")){
            System.out.print("autumn");
        }
        if(Month.equals("November")){
            System.out.print("autumn");
        }
        if(Month.equals("December")){
             if(Day_<=21){
            System.out.print("autumn");}else{
                System.out.print("Winter");
            }
        }

    }}