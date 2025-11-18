// 1118 ch05_상속

class Car {
    int speed; // private로 캡슐화 해야함 (상속 설명 단계에선 패스)

    }

class Taxi extends Car { // Car를 상속받는 관계
    int fare;
}

// Main 클래스
public class Main {
    public static void main(String[] args) {
        Taxi sonata = new Taxi();

        sonata.speed = 30;
        sonata.fare = 3500;
        System.out.println(sonata.speed+" "+sonata.fare);
        }
    }
