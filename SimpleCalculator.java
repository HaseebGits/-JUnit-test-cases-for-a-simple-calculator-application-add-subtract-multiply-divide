public class SimpleCalculator {
    public double addition(double a, double b){
        return a+b;
    }
    public double subtraction(double a, double b){
        return a-b;
    }
    public double multiplication(double a, double b){
        return a*b;
    }
    public double divide(double a, double b) {
        if(b==0) {
            throw new ArithmeticException("Cannot divde by zero");
        }
        return a/b;
    }
}
