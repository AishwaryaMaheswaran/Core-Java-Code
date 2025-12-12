package COREJAVA;


interface Engine {
 void design();
}

interface Tyre {
 void manufacture();
}


class CarEngine implements Engine {
 public void design() {
     System.out.println("Car Engine Designed");
 }
}

class CarTyre implements Tyre {
 public void manufacture() {
     System.out.println("Car Tyre Manufactured");
 }
}

//Concrete Products for TRUCK
class TruckEngine implements Engine {
 public void design() {
     System.out.println("Truck Engine Designed");
 }
}

class TruckTyre implements Tyre {
 public void manufacture() {
     System.out.println("Truck Tyre Manufactured");
 }
}

interface VehiclePartsFactory {
 Engine createEngine();
 Tyre createTyre();
}

class CarPartsFactory implements VehiclePartsFactory {
 public Engine createEngine() {
     return new CarEngine();
 }
 public Tyre createTyre() {
     return new CarTyre();
 }
}

class TruckPartsFactory implements VehiclePartsFactory {
 public Engine createEngine() {
     return new TruckEngine();
 }
 public Tyre createTyre() {
     return new TruckTyre();
 }
}


public class AbstractFactoryDemo {
 public static void main(String[] args) {
     
   
     String vehicleType = "car";

     VehiclePartsFactory factory;

     if(vehicleType.equalsIgnoreCase("car")) {
         factory = new CarPartsFactory();
         System.out.println("Selected: CAR Parts Factory");
     } else {
         factory = new TruckPartsFactory();
         System.out.println("Selected: TRUCK Parts Factory");
     }

     
     Engine engine = factory.createEngine();
     Tyre tyre = factory.createTyre();

     engine.design();
     tyre.manufacture();
 }
}
