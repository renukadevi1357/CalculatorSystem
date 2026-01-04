public class Calculator implements CalculatorInterface{
    private int calculatorId;
    private int result;
    private UserInterface user;

    public int getCalculatorId() {
        return calculatorId;
    }

    public void setCalculatorId(int calculatorId) {
        this.calculatorId = calculatorId;
    }

    public int getResult() {
        return result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public UserInterface getUser() {
        return user;
    }

    public void setUser(UserInterface user) {
        this.user = user;
    }
    //overload
    public int calculate(int a){
        return a+a;

    }
    public int calculate(int a,int b ){
        return a+b ;
    }
    public int calculate(int a,int b,int c){
        return a+b+c;
    }
    public int compute() {
        return user.getNum1() + user.getNum2();
    }

}
