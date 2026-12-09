import java.util.Locale;

public class Chronometer{

    private String state;
    private long time;
    private long startTime;
    private long endTime;
    private double result;

    public Chronometer(){
        state = "off";
        time = 0;
        endTime = 0;
        startTime = 0;
        result = 0.0;
    }

    public String getElapsedTime(){
        if (isTimeReady() == true) {
            result = time;
            result = result / 1000000000.0;
            return String.format(Locale.US, "%.4f", result);
        } else {
            return "0.0000";
        }
    }

    public boolean isRunning(){
        if ("running".equals(state)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isTimeReady(){
        if ("ready".equals(state)) {
            return true;
        } else {
            return false;
        }
    }

    public void reset(){
        time = 0;
        startTime = 0;
        endTime = 0;
        state = "off";
    }

    public void start(){
        time = 0;
        startTime = System.nanoTime();
        state = "running";
    }

    public void stop(){
        if ("running".equals(state)) {
            endTime = System.nanoTime();
            state = "ready";
            time = endTime - startTime;
        }
    }

    @Override
    public String toString(){
        return "Chronometer " + state + " time: " + getElapsedTime();
    }
}
