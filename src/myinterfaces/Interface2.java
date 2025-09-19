package myinterfaces;
@FunctionalInterface
public interface Interface2 {
 public static final int NUM = 55;
    void print();

    private double calculate(int number1, int number2){
        info();
        return number1 + number2;
    }
    static void info(){
        System.out.println("Static method of interface 2");
    }
    default int myAge(){
        System.out.println("calculate(20,40) = " + calculate(20, 40));
        info();
        return 42;
    }
}
