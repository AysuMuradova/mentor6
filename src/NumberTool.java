public class NumberTool <T extends Number>{
    T value;
    public double cube(T value){

        return Math.pow(value.doubleValue(), 3);
    }
}
