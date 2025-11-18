import eniso.*;

public class CalcImpl extends CalcPOA {
    public int div(int a, int b) throws DivByZeroException {
        System.out.println("Server: Calculating " + a + " / " + b);

        if (b == 0) {
            System.out.println("Server: Error - Division by zero!");
            throw new DivByZeroException("Cannot divide by zero");
        }

        int result = a / b;
        System.out.println("Server: Result = " + result);
        return result;
    }
}