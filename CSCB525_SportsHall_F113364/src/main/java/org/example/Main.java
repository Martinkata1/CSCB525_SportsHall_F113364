package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        SportsHall hall = new SportsHall(20, 40, 60);

        /**
         * 10+ groups
         */
        List<Group> g1 = Arrays.asList(
                new Group(5, SeatCategory.VIP),
                new Group(8, SeatCategory.STANDARD),
                new Group(10, SeatCategory.ECONOMY)
        );

        List<Group> g2 = Arrays.asList(
                new Group(6, SeatCategory.VIP),
                new Group(12, SeatCategory.STANDARD)
        );

        List<Group> g3 = Arrays.asList(
                new Group(15, SeatCategory.ECONOMY),
                new Group(5, SeatCategory.STANDARD)
        );

        List<Group> g4 = Arrays.asList(
                new Group(7, SeatCategory.VIP),
                new Group(10, SeatCategory.ECONOMY)
        );

        Thread e1 = new Thread(new Entrance("Вход 1", hall, g1));
        Thread e2 = new Thread(new Entrance("Вход 2", hall, g2));
        Thread e3 = new Thread(new Entrance("Вход 3", hall, g3));
        Thread e4 = new Thread(new Entrance("Вход 4", hall, g4));

        e1.start();
        e2.start();
        e3.start();
        e4.start();

        e1.join();
        e2.join();
        e3.join();
        e4.join();

        hall.printResult();
    }
}
