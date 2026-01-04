public class Multiplier extends Calculator implements MultiplierInterface {



    public Multiplier (int calculatorId){
        this.setCalculatorId(calculatorId);
    }
    public Multiplier(){
    }
    @Override
    public int compute (){
        return getUser().getNum1()*getUser().getNum2()*getUser().getNum3();
    }


}
