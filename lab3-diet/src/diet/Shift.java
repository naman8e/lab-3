package diet;

public class Shift {
    private Time openingTime;
    private Time closingTime;

    public Shift(String open, String close){
        this.openingTime = new Time(open);
        this.closingTime = new Time(close);
    } 

    public Time getOpeningTime() {
        return this.openingTime;
    }
    public Time getClosingTime() {
        return this.closingTime;
    }

public boolean includes(Time t) {
    

    return ((openingTime.compareTo(t) <= 0) && (t.compareTo(closingTime))<0);
}

}
