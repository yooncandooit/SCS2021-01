// 1118 ch05_상속

class Car {
    private int speed; // private로 캡슐화 해야함

    Car(){
        System.out.println("Car 생성자"); // 부모에선 set보단, 생성자로 초기화하는게 좋음
    }

    Car(int speed) {
        this.speed = speed;
    }

    int getSpeed() {
        return speed;
    }

    void setSpeed(int speed) {
        this.speed = speed;
    }

    }

class Taxi extends Car { // Car를 상속받는 관계

    int fare;

    Taxi(int fare) {
        this.fare = fare;
    }

    Taxi(int f, int s) {
        super(s); // super는 맨 위에 있어야함
        fare = f;
    }

    void show() {
        System.out.println(getSpeed()+" "+fare);
    }

    int getFare() {
        return fare;
    }// 1118 ch05_상속

    class Car {
        private int speed; // private로 캡슐화 해야함

        Car(){
            System.out.println("Car 생성자"); // 부모에선 set보단, 생성자로 초기화하는게 좋음
        }

        Car(int speed) {
            this.speed = speed;
        }

        int getSpeed() {
            return speed;
        }

        void setSpeed(int speed) {
            this.speed = speed;
        }

    }

    class Taxi extends Car { // Car를 상속받는 관계

        int fare;

        Taxi(int fare) {
            this.fare = fare;
        }

        Taxi(int f, int s) {
            super(s); // super는 맨 위에 있어야함!!
            fare = f;
        }

        void show() {
            System.out.println(getSpeed()+" "+fare);
        }

        int getFare() {
            return fare;
        }

        void setFare(int fare) {
            this.fare = fare;
        }
    }

    // Main 클래스
    public class Main {
        public static void main(String[] args) {
            Taxi sonata = new Taxi(3500, 30);

//            sonata.setSpeed(30);
//            sonata.setFare(3500);

            // System.out.println(sonata.getSpeed()+" "+sonata.getFare());
            sonata.show();
        }
    }


    void setFare(int fare) {
        this.fare = fare;
    }
}

// Main 클래스
public class Main {
    public static void main(String[] args) {
        Taxi sonata = new Taxi(3500, 30);

        sonata.setSpeed(30);
        sonata.setFare(3500);

        // System.out.println(sonata.getSpeed()+" "+sonata.getFare());
        sonata.show();
        }
    }
