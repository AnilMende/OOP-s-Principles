package Inheritance;

public class BoxWeight extends  Box {

    double weight;

    public BoxWeight() {
        this.weight = -1;
        //this.l;
    }

    BoxWeight (BoxWeight other){
        super(other);
        this.weight = other.weight;
    }

    BoxWeight (double side, double weight){
        super(side);
        this.weight = weight;
    }

    public  BoxWeight(double l, double h, double w, double weight){
        super(l, w, h); // this is calling the parent class constructor
        //used to initialise values present in the parent class
        this.weight = weight;
    }


}
