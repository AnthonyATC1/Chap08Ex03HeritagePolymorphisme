package be.atc.chap08.ex03;

public class AllVehicles {

    public static void main(String[] args) {

        MotorVehicle[] vehicles = new MotorVehicle[6];

        vehicles[0] = new Car("CRX", 5);
        vehicles[1] = new Car("CORVETTE");

        vehicles[2] = new Moto("HONDA", 6);
        vehicles[3] = new Moto("SUZUKI", 3);

        vehicles[4] = new Truck("VOLVO");
        vehicles[5] = new Truck("MAN", 10);

        System.out.println("Test véhicules");

        for (MotorVehicle v : vehicles) {

            System.out.println("***************** Démarrer le véhicule " + v.getModel() + " *********************");

            if (v.getFuel() == 0)
            {
                v.refillFuel(20);
            }

            v.startEngine();

            for (int i = 0; i < 3; i++) {

                int remaining = v.driveVehicle(10);

                if (remaining == 0) {
                    System.out.println("Panne d'essence");
                    v.refillFuel(50);
                }
            }
            v.stopEngine();
        }
    }
}
