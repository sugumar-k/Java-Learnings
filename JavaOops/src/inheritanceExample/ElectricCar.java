package inheritanceExample;

public class ElectricCar extends Cars {
    public ElectricCar(){
        this.engineType="Electic";


    }
    
    public void engineType(){
        System.out.println("EngineType:"+this.engineType);

    }
}