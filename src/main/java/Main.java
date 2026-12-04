import java.util.ArrayList;
import java.util.Scanner;

// Class 'Car' is public, should be declared in a file named 'Car.java'
// Уточнил у ИИ причину ошибки и решение
class Car {
    String brand;
    int speed;

    Car(String brand, int speed){
        this.brand = brand;
        this.speed = speed;
    }
}

class Race {
    String winner = "";
    int maxMileage = -1;

    void setWinner(Car member){
        if (member.speed * 24 > maxMileage){
            maxMileage = member.speed * 24;
            winner = member.brand;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Car> cars = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        for (int i = 1; i < 4; i++){
            System.out.println("Введите марку " + i + " машины:");
            String brand = scanner.next();
            int speed = -1;
            while (speed < 0 || speed > 250){
                System.out.println("Введите её скорость (от 0 до 250):");
                if (scanner.hasNextInt()){ // Спросил у ИИ про .hasNextInt()
                    speed = scanner.nextInt();
                    if (speed < 0 || speed > 250){
                        System.out.println("Невалидная скорость");
                        }
                    } else {
                    System.out.println("Введите целое число");
                    scanner.nextLine(); //был бесконечный цикл, спросил у ИИ
                }
                }
            cars.add(new Car(brand, speed));
        }
        Race race = new Race();
        for (Car current: cars){
            race.setWinner(current);
        }
        System.out.println("Самая быстрая машина: " + race.winner);
    }
}