import java.util.Scanner;

public class calendarTask{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("");
        String date = sc.next();
        
        MyCalendar c = new MyCalendar(date);
        
        String dayOfWeek = c.weekDay(date);

        System.out.println(dayOfWeek);

        sc.close();
    }
}
