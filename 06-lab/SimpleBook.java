public class SimpleBook{
    private String author;
    private String title;
    private int yearOfPublication;
    private String state;

    public SimpleBook(String author, String title, int yearOfPublication){
        this.author = author;
        this.title = title;
        this.yearOfPublication = yearOfPublication;
        this.state = "available";
    }

    public String setState(String newState){
        if ("on-loan".equals(newState) ||
            "not loanable".equals(newState) ||
            "unknown".equals(newState) ||
            "available".equals(newState)){
            String previousState = this.state;
            this.state = newState;
            return previousState;
        } else {
            return "ERROR";
        }
    }

    @Override
    public String toString(){
        return "\"" + title + "\"" + " by " + author +
        " (" + yearOfPublication + ") state: " + state;
    }
}
