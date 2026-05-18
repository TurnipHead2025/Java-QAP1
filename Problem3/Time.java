//Sheri Evangelene
//May 16-23 2026
//QAP1


public class Time {
    private int hour;  //instance var or fields 
    private int minute;
    private int second;


    //constructor
    public Time(int hour, int minute, int second){
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    //methods

    // get methods returns the value of each field
    public int getHour(){
        return this.hour;
    }

    public int getMinute(){
        return this.minute;
    }

    public int getSecond(){
        return this.second;
    }

    //set method, sets the variable
    public void setHour(int hour){
        this.hour= hour;
    }

    public void setMinute(int minute){
        this.minute = minute;
    }

    public void setSecond(int second){
        this.second = second;
    }

    public void setTime(int hour, int minute, int second){
      this.hour = hour;
      this.minute = minute;
      this.second = second;
    }

// method to add a second and rollover into minutes/hours. Return this instance
    public Time nextSecond(){
       this.second++;
       if (second == 60){
        second = 0;
        minute++;
        if(minute == 60){
            minute = 0;
            hour++;
            if (hour == 24){
            hour = 0;
            }
        }
       }
       return this;
    }

    //  method to subract a secondand rollover into minutes/hours
    public Time previousSecond(){
       this.second--;
       if(second == -1){
        second= 59;
        minute--;
        if (minute == -1){
            minute = 59;
            hour--;
        if (hour == -1) {
            hour = 23;
        }   
        }
       }
       return this;
    }


    // format string with leading zero. % start of format. 02/ pad with zero, 2 spaces.d for int
    public String toString(){
        return String.format("%02d:%02d:%02d", hour, minute, second);
}
}
