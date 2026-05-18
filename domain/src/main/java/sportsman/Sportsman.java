package sportsman;

import java.time.LocalTime;

public class Sportsman implements Comparable<Sportsman> {
    private final int id;
    private final int skillLevel;
    private final double randomCoefficient;
    private final boolean isTracked;

    private final double weightDifficulty;
    private final double weightCondition;

    private final int startNodeId;
    private final LocalTime startTime;

    public Sportsman(int id, int skillLevel, double randomCoefficient, boolean isTracked,
                     double weightDifficulty, double weightCondition,
                     int startNodeId, LocalTime startTime) {
        this.id = id;
        this.skillLevel = skillLevel;
        this.randomCoefficient = randomCoefficient;
        this.isTracked = isTracked;
        this.weightDifficulty = weightDifficulty;
        this.weightCondition = weightCondition;
        this.startNodeId = startNodeId;
        this.startTime = startTime;
    }

    @Override
    public int compareTo(Sportsman other) {
        return this.startTime.compareTo(other.startTime);
    }

    @Override
    public String toString() {
        return "Sportsman with id: " + id ;
    }

    public int getId() {
        return id;
    }

    public int getStartNodeId() {
        return startNodeId;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public double getRandomCoefficient() {
        return randomCoefficient;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    public double getWeightDifficulty() {
        return weightDifficulty;
    }

    public double getWeightCondition() {
        return weightCondition;
    }

    public boolean isTracked() { return isTracked; }
}