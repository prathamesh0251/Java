package assignment1;


class MyDateDemo {
    int dd, mm, yy;

    // Default constructor
    MyDateDemo() {
        this.dd = 1;
        this.mm = 1;
        this.yy = 2000;
    }

    
    MyDateDemo(int dd, int mm, int yy) {
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
    }

   
    void displayDate() {
        System.out.println("Date: " + this.dd + "-" + this.mm + "-" + this.yy);
    }
}

public class MyDate{
    public static void main(String[] args) {
       
        MyDateDemo date1 = new MyDateDemo();
        date1.displayDate();

       
        MyDateDemo date2 = new MyDateDemo(21, 8, 2025);
        date2.displayDate();
    }
}
