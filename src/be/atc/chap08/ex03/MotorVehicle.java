package be.atc.chap08.ex03;

public class MotorVehicle extends Vehicle implements Engine {

    private int fuel;

    public MotorVehicle(String model) {
        super(model);
    }

    public MotorVehicle(String model, int fuel) {
        super(model);
        this.fuel = fuel;
    }

    @Override
    public boolean startEngine() {
        if (fuel > 0) {
            fuel--;
            System.out.println("Moteur démarre avec " + fuel + " litres");
            return true;
        }
        return false;
    }

    @Override
    public void stopEngine() {
        System.out.println("Moteur arrêté");
    }

    @Override
    public int driveVehicle(int consumption) {
        int used = Math.min(consumption, fuel);
        fuel -= used;

        if (used > 0) {
            System.out.println("Moteur utilise " + used + " litres");
        }

        return fuel;
    }

    @Override
    public void refillFuel(int amount) {
        fuel += amount;
        System.out.println("Plein avec " + amount + " litres");
    }

    public int getFuel() {
        return fuel;
    }
}
