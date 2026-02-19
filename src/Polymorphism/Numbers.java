package Polymorphism;

public class Numbers {

    int sum (int a, int b){
        return a + b;
    }

    int sum (int a, int b, int c){
        return a + b + c;
    }

    //Checking and selecting which method to run happens in the compile time
    //that's why it is called as compile-time polymorphism

    public static void main(String[] args) {
        Numbers obj = new Numbers();

        System.out.println(obj.sum(2,4));
        System.out.println(obj.sum(3,6,7));
    }
}
