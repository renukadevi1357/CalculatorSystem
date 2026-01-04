public class Adder extends Calculator  implements AdderInterface{



    public Adder (int calculatorId){
        this.setCalculatorId(calculatorId);
    }
    public Adder(){

    }
    @Override
    public int compute(){
        return getUser().getNum1()+getUser().getNum2()+getUser().getNum3();
    }

}
