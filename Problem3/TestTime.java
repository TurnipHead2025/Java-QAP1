//Sheri Evangelene
//May 16-23 2026
//QAP1


public class TestTime {
    public static void main(String args[]){

        // create two new Time objects
        Time t1 = new Time( 12, 25, 58);
        Time t2= new Time(8,8, 8);

        
        // set the time of each obj
        t1.setTime(21,10,15);
        t2.setTime(10, 20, 25);

        //print out both obj plus a blank line for  readability
        System.out.println(t1);
        System.out.println(t2);
        System.out.println();

        // Call the next second method for the t1 obj. Call the previous second method for the t2 obj
        t1.nextSecond();
        t2.previousSecond();

        // Print the objects with the new values
        System.out.println(t1);
        System.out.println(t2);
    }
}
