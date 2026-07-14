package com.transit_trouble.models;

public class GameTimer {

    private double elapsedTime;

    public void start(){
        elapsedTime = 0;
    }

    public void update(float delta, float timeMultiplier) {
        elapsedTime += delta * timeMultiplier;
    }

    public long elapsedSeconds() {
        return (long) elapsedTime;
    }

    public String getFormattedTime(){
        long elapsedSeconds = elapsedSeconds();

        long hours = elapsedSeconds/3600;
        long minutes = (elapsedSeconds % 3600) / 60;
        long seconds = elapsedSeconds % 60;

        if(hours > 0){
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        }
        else{
            return String.format("%02d:%02d", minutes, seconds);
        }
    }
}
