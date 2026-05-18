package io;

import map.graph.Lift;
import map.graph.Node;
import map.graph.Route;
import sportsman.Sportsman;
import map.graph.Coordinates;
import interfaces.io.IInputProvider;
import java.time.LocalTime;
import java.util.Scanner;

public class ResortConsoleInputProvider implements IInputProvider {
    private final Scanner scanner;

    private Node[] nodes;
    private Lift[] lifts;
    private Route[] routes;
    private Sportsman[] sportsmen;

    public ResortConsoleInputProvider() {
        this.scanner = new Scanner(System.in);
        parse();
    }

    private void parse() {
        readNodes();

        scanner.nextLine();
        readLifts();

        scanner.nextLine();
        readRoutes();

        scanner.nextLine();
        readSportsmen();
    }

    private void readNodes() {
        int nodesCount = Integer.parseInt(scanner.nextLine().trim());
        nodes = new Node[nodesCount];
        for (int i = 0; i < nodesCount; ++i) {
            String[] nodeStringData = scanner.nextLine().trim().split("\\s+");
            boolean isTracked = nodeStringData.length == 4 && nodeStringData[3].equals("s");
            nodes[i] = new Node(
                    Integer.parseInt(nodeStringData[0]),
                    new Coordinates(Integer.parseInt(nodeStringData[1]), Integer.parseInt(nodeStringData[2])),
                    isTracked,
                    i
            );
        }
    }

    private void readLifts() {
        int count = Integer.parseInt(scanner.nextLine().trim());
        lifts = new Lift[count];
        for (int i = 0; i < count; ++i) {
            String[] data = scanner.nextLine().trim().split("\\s+");
            // 0: start, 1: end, 2: timeGap, 3: capacity, 4: travelTime
            lifts[i] = new Lift(
                    Integer.parseInt(data[0]),
                    Integer.parseInt(data[1]),
                    Integer.parseInt(data[4]),
                    Integer.parseInt(data[2]),
                    Integer.parseInt(data[3]),
                    i
            );
        }
    }

    private void readRoutes() {
        int count = Integer.parseInt(scanner.nextLine().trim());
        routes = new Route[count];
        for (int i = 0; i < count; ++i) {
            String[] data = scanner.nextLine().trim().split("\\s+");
            // 0: start, 1: end, 2: difficulty, 3: travelTime, 4: baseAttractiveness, 5: durability
            routes[i] = new Route(
                    Integer.parseInt(data[0]),
                    Integer.parseInt(data[1]),
                    Integer.parseInt(data[3]),
                    Integer.parseInt(data[2]),
                    Double.parseDouble(data[4]),
                    Double.parseDouble(data[5]),
                    i
            );
        }
    }

    private void readSportsmen() {
        int groupsCount = Integer.parseInt(scanner.nextLine().trim());

        String[][] groupsRaw = new String[groupsCount][3];
        int totalSportsmenCount = 0;

        for (int i = 0; i < groupsCount; i++) {
            groupsRaw[i][0] = scanner.nextLine().trim();
            groupsRaw[i][1] = scanner.nextLine().trim();
            groupsRaw[i][2] = scanner.nextLine().trim();
            totalSportsmenCount += Integer.parseInt(groupsRaw[i][0].split("\\s+")[0]);
        }

        sportsmen = new Sportsman[totalSportsmenCount];
        int globalId = 0;

        for (int i = 0; i < groupsCount; i++) {
            String[] line1 = groupsRaw[i][0].split("\\s+");
            String[] line2 = groupsRaw[i][1].split("\\s+");
            String[] line3 = groupsRaw[i][2].split("\\s+");

            int countInGroup = Integer.parseInt(line1[0]);
            int skillLevel = Integer.parseInt(line1[1]);
            double randomCoeff = Double.parseDouble(line1[2]);
            boolean isTracked = line1.length == 4 && line1[3].equals("s");

            double weightDifficulty = Double.parseDouble(line2[0]);
            double weightCondition = Double.parseDouble(line2[1]);

            int startNodeId = Integer.parseInt(line3[0]);

            LocalTime startTime = LocalTime.parse(line3[1]);
            int delaySeconds = (countInGroup > 1 && line3.length >= 3) ? Integer.parseInt(line3[2]) : 0;

            for (int j = 0; j < countInGroup; j++) {
                sportsmen[globalId] = new Sportsman(
                        globalId,
                        skillLevel,
                        randomCoeff,
                        isTracked,
                        weightDifficulty,
                        weightCondition,
                        startNodeId,
                        startTime.plusSeconds((long) j * delaySeconds)
                );
                globalId++;
            }
        }
    }

    @Override
    public Node[] getNodes() { return nodes; }

    @Override
    public Route[] getRoutes() { return routes; }

    @Override
    public Lift[] getLifts() { return lifts; }

    @Override
    public Sportsman[] getSportsmen() { return sportsmen; }
}