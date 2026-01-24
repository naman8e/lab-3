package diet;

public class Time implements Comparable<Time> {

    private int hours;
    private int minutes;

    public Time(String time) {
        String[] times = time.split(":");
        this.hours = Integer.parseInt(times[0]);
        this.minutes = Integer.parseInt(times[1]);
    }

    public int getMinutes() {
        return this.minutes;
    }

    public int getHours() {
        return this.hours;
    }

    @Override
    public int compareTo(Time o) {
        int thisTotal = this.hours * 60 + this.minutes;
        int otherTotal = o.hours * 60 + o.minutes;
        return thisTotal - otherTotal;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hours, minutes);
    }
    // END OF LAB 3
}