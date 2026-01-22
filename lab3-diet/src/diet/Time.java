package diet;

public class Time implements Comparable<Time>{

    private int hours;
    private int minutes;

    public Time(String time){
        String[] times = time.split(":");

        this.hours =Integer.parseInt(times[0])*60;
        this.minutes = Integer.parseInt(times[1]);

    }

    public int getMinutes(){
        return this.minutes;
    }

    public int getHours(){
        return this.hours;
    }

    @Override
    public int compareTo(Time o) {
           return (getHours() + getMinutes()) - (o.getHours() + o.getMinutes());
    }

}
