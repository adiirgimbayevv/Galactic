package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.*;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.*;
import edu.narxoz.galactic.drones.*;
import edu.narxoz.galactic.task.*;

public class Main {
    public static void main(String[] args) {
        Dispatcher dispatcher=new Dispatcher();
        Planet mars=new Planet("Mars", 0, 0, "CO2");
        SpaceStation alpha=new SpaceStation("Alpha-1", 100, 100, 5);
        Cargo heavyBox=new Cargo(500, "Mining Equipment");
        LightDrone tiny=new LightDrone("L-01", 100);
        HeavyDrone titan=new HeavyDrone("H-99", 1000);
        DeliveryTask task=new DeliveryTask(mars, alpha, heavyBox);

        Result r1=dispatcher.assignTask(task, tiny);
        System.out.println("Assign to LightDrone: "+r1.ok()+" (Reason: "+r1.reason()+")");
        Result r2=dispatcher.assignTask(task, titan);
        System.out.println("Assign to HeavyDrone: "+r2.ok());
        System.out.println("Estimated time: "+task.estimateTime()+" min");
        dispatcher.completeTask(task);
        System.out.println("Final Task State: "+task.getState());
        System.out.println("Final Drone Status: "+titan.getStatus());
    }
}