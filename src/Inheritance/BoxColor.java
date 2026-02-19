package Inheritance;

public class BoxColor extends  BoxWeight{

    String color;

    BoxColor () {
        super();
        this.color = "";
    }

    public BoxColor (double l, double h, double w, double weight, String color){
        super(l, h, w, weight);
        this.color = color;
    }

    public BoxColor (double side, double weight, String color){
        super(side, weight);
        this.color = color;
    }
}
