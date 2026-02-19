package Inheritance;

public class Main {
    public static void main(String[] args) {
//        Box box = new Box(6,2,3);

//        Box box2 = new Box( box );

//        System.out.println(box.l + " " + box.h + " " + box.w);
        BoxWeight box3 = new BoxWeight();
        BoxWeight box4 = new BoxWeight(1,2,3,4);
        System.out.println(box3.h + " " + box3.weight);
        System.out.println(box4.h + " " + box4.weight);

        //box5 is the reference of type Box => box5 can use properties in Box
        //and object of BoxWeight
        Box box5 = new BoxWeight(2,3,4,5);

        BoxPrice box = new BoxPrice();

    }
}
