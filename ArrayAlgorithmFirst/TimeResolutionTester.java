/**  
    calculates the resolution at which the time is updated by the operating
    system<br>
    naive class, which can produce erroneous results in multi-process systems 
   
   @author A. Luchetta
   @version 11-Nov-2016
*/
public class TimeResolutionTester
{
   public static void main(String[] args)
   {
      long t = System.currentTimeMillis();
      
      while (t == System.currentTimeMillis())
         ;
         
      System.out.println("Resolution = " + (System.currentTimeMillis() - t) + " ms");
   }
}
