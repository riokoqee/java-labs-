/**
   Test class of the Chronometer class
   
   @author A. Luchetta
   @version 20201027
   
*/
public class ChronometerTester
{
   public static void main(String[] args)
   {
      final int TIME_SLICE = 10000000;

      Chronometer s = new Chronometer();     
      System.out.println(s);
      
      // measure 1 - repeats computation of square root function many times
      s.start();
      for (int i = 0; i < TIME_SLICE; i++)
      {
         Math.sqrt(2 + i);
      }
      s.stop();
      String s1 = s.toString();
      s.reset();
      
      // measure 2 - repeats computation of sine function many times
      s.start();
      for (int i = 0; i < TIME_SLICE; i++)
      {
         Math.sin(2 + i);
      }
      s.stop();
      String s2 = s.toString();
      s.reset();

      // measure 3 - repeats computation of cosine function many times
      s.start();
      for (int i = 0; i < TIME_SLICE; i++)
         Math.cos(2 + i);
      s.stop();
      String s3 = s.toString();      
      s.reset(); 
      
      // measure 4
      s.start();
      for (int i = 0; i < TIME_SLICE; i++)
         Math.cos(2 + i);
      String s4 = s.toString();
      //s.stop() I do not stop the chronometer
      s.reset();       
      
      System.out.println(s1);
      System.out.println(s2);  
      System.out.println(s3);
      System.out.println(s4);                                     
   }
}
