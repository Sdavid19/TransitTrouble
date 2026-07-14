package com.transit_trouble.models.roadobject;

import com.transit_trouble.models.utils.Direction;
import java.util.EnumMap;

public class TrafficLight {

    private EnumMap<Direction, Float> greenLightDuration;
    private Direction currentGreenDirection;
    private float timeSinceLastSwitch;

    public TrafficLight(){
        this.greenLightDuration = new EnumMap<>(Direction.class);
        this.currentGreenDirection = null;
        this.timeSinceLastSwitch = 0;
    }

    public void setGreenLightDuration(EnumMap<Direction, Float> greenLightDuration) {
        this.greenLightDuration = greenLightDuration;
    }

    public void update(float deltaTime){

        if (greenLightDuration == null || greenLightDuration.isEmpty()) {
            return;
        }

        if (currentGreenDirection == null || !greenLightDuration.containsKey(currentGreenDirection)) {
            currentGreenDirection = greenLightDuration.keySet().iterator().next();
        }

        timeSinceLastSwitch += deltaTime;

        float duration = greenLightDuration.getOrDefault(currentGreenDirection, 3f);

        if(timeSinceLastSwitch >= duration){
            switchToNextDirection();
            timeSinceLastSwitch = 0;
        }
    }

    private void switchToNextDirection(){
        for (Direction d : Direction.values()) {
            if (greenLightDuration.containsKey(d) &&
                    d.ordinal() > currentGreenDirection.ordinal()) {
                currentGreenDirection = d;
                return;
            }
        }

        // loop restart
        for (Direction d : Direction.values()) {
            if (greenLightDuration.containsKey(d)) {
                currentGreenDirection = d;
                return;
            }
        }
    }

    public void addDuration(Direction dir, float time){
        greenLightDuration.put(dir, time);
    }

    public boolean canGo(Direction dir) {
        return dir == currentGreenDirection;
    }

    public Direction getCurrentGreenDirection() {
        return currentGreenDirection;
    }
}
