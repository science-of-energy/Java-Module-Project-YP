//«24 часа Ле-Мана»
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        // System.out.println("Hello world!");

        Scanner scanner = new Scanner(System.in);

        Race race = new Race();

        int maxCarCount = 3;

            for (int i = 1; i <= maxCarCount; i++) {
                String name = readName(scanner, i);
                int speed = readSpeed(scanner, i);
                race.setNewLeader(new Car(name, speed));
            }

            System.out.println();
            System.out.println("Самая быстрая машина: " + race.getLeaderName());
            System.out.println("Пройденная дистанция: " + race.getLeaderDistance() + " км");

            scanner.close();


    }
    private static String readName(Scanner scanner, int number) {
        while (true) {
            System.out.println("— Введите название машины №" + number + ": ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Неправильное название: строка не должна быть пустой. Попробуйте снова.");
        }
    }

    private static int readSpeed(Scanner scanner, int number) {
        while (true) {
            System.out.println("— Введите скорость машины №" + number + ": ");

            if (scanner.hasNextInt()) {
                int speed = scanner.nextInt();
                scanner.nextLine();
                if (speed > 0 && speed <= 250) {
                    return speed;
                }
                System.out.println("Неправильная скорость! Должна быть не более " + 250 + ". Укажите снова.");

            } else {
                scanner.nextLine();
                System.out.println("Неправильная скорость: должно быть целое число. Укажите снова.");
            }
        }
    }
}

class Car {
    private final String name;
    private final int speed;

    public Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }
}
class Race {
    private String leaderName = "";
    private int leaderDistance = 0;

    public void setNewLeader(Car car) {

        int distance = car.getSpeed()*24;

        if ( distance > leaderDistance) {
            leaderDistance = distance;
            leaderName = car.getName();
            }
        }

    public String getLeaderName() {

        return leaderName;
    }

    public int getLeaderDistance(){

        return leaderDistance;
    }

}


