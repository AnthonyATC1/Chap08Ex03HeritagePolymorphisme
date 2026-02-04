package be.atc.chap08.ex03;

public class Moto extends MotorVehicle {
    public Moto(String model) {
        super(model);
    }

    public Moto(String model, int fuel) {
        super(model, fuel);
    }

    @Override
    public int driveVehicle(int consumption) {
        return super.driveVehicle(consumption / 2);
    }
}
