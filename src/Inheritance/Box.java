package Inheritance;

public class Box {
    private double l;
    double h;
    double w;

    //constructor with no arguments
    Box () {
        this.l = -1;
        this.h = -1;
        this.w = -1;
    }

    //constructor with one argument and makes all the arguments equal
    //cube
    Box (double side){
        this.l = side;
        this.h = side;
        this.w = side;
    }

    //constructor takes 3 arguments
    Box (double l, double h, double w){
        this.l = l;
        this.h = h;
        this.w = w;
    }

    //constructor that takes another type of box
    Box ( Box old ){
        this.l = old.l;
        this.h = old.h;
        this.w = old.w;
    }

    public void information(){
        System.out.println("Running the Box");
    }
}
