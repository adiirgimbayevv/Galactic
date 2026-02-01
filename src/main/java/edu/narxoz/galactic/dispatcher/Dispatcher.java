package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

public class Dispatcher {
    public Result assignTask(DeliveryTask task, Drone drone) {
        if (task==null||drone==null) return new Result(false, "Null input");
        if (drone.getStatus()!=DroneStatus.IDLE) return new Result(false, "Drone is busy");
        if (task.getCargo().getWeightKg()>drone.getMaxPayloadKg()) return new Result(false, "Overweight");
        if (task.getState()!=TaskState.CREATED) return new Result(false, "Task already processed");
        task.setAssignedDrone(drone);
        task.setState(TaskState.ASSIGNED);
        updateDroneStatus(drone, DroneStatus.IN_FLIGHT);
        return new Result(true, null);
    }

    public Result completeTask(DeliveryTask task) {
        if (task==null||task.getState()!=TaskState.ASSIGNED)
            return new Result(false, "Invalid task state");
        Drone drone=task.getAssignedDrone();
        task.setState(TaskState.DONE);
        updateDroneStatus(drone, DroneStatus.IDLE);
        return new Result(true, null);
    }
    private void updateDroneStatus(Drone drone, DroneStatus status) {
    }
}