// 1118 ch05_상속

class Car {

    private int speed; // private로 캡슐화 해야함

    int getSpeed() {
        return speed;
    }

    void setSpeed(int speed) {
        this.speed = speed;
    }

    }

class Taxi extends Car { // Car를 상속받는 관계

    int fare;

    int getFare() {
        return fare;
    }

    void setFare(int fare) {
        this.fare = fare;
    }

    void show() {
        System.out.println(getSpeed()+" "+fare);
    }
}

// Main 클래스
public class Main {
    public static void main(String[] args) {
        Taxi sonata = new Taxi();

        sonata.setSpeed(30);
        sonata.setFare(3500);

        // System.out.println(sonata.getSpeed()+" "+sonata.getFare());
        sonata.show();
        }
    }
