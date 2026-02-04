package be.atc.chap08.ex03;

public class Car extends MotorVehicle {
    public Car(String model) {
        super(model);
    }

    public Car(String model, int fuel) {
        super(model, fuel);
    }

    @Override
    public int driveVehicle(int consumption) {
        return super.driveVehicle(consumption);
    }

}
