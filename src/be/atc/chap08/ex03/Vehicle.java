package be.atc.chap08.ex03;

public abstract class Vehicle {

    private String model;

    public Vehicle() {
    }

    public Vehicle(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public abstract boolean startEngine();

    public abstract void stopEngine();

    public abstract int driveVehicle(int consumption);
}
