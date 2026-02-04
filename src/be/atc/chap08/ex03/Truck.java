package be.atc.chap08.ex03;

public class Truck extends MotorVehicle {

    public Truck(String model) {
        super(model);
    }

    public Truck(String model, int fuel) {
        super(model, fuel);
    }

    @Override
    public int driveVehicle(int consumption) {
        return super.driveVehicle(consumption * 2);
    }

}
