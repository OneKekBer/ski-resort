package resort;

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
}