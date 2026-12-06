public class SimpleTrafficLight{
    private String state;

    public SimpleTrafficLight() {
        state = "red";
    }

    public String getState(){
        return state;
    }

    public void next(){
        if ("green".equals(state)) {
            state = "yellow";
        } else if ("yellow".equals(state)) {
            state = "red";
        } else if ("red".equals(state)) {
            state = "green";
        }
    }

    @Override
    public String toString(){
        return "SimpleTrafficLight: " + state;
    }
}
