public class Padlock{

    private String aKey;
    private String state;

    public Padlock(){
        aKey = "0000";
        state = "open";
    }

    public void close(){
        if ("open".equals(state)) {
            state = "locked";
        }
    }

    public void open(String key){
        if (aKey.equals(key) && "locked".equals(state)) {
            state = "open";
        }
    }

    public void setCombination(String oldKey, String newKey){
        if (aKey.equals(oldKey)) {
            aKey = newKey;
        }
    }

    @Override
    public String toString(){
        return "Padlock is " + state + ", combination is \"" + aKey + "\"";
    }
}
