import java.util.*;

class King {
    private String name;
    private int order;

    public King() {} // 기본 생성자

    King(String name, int order) {
        this.name = name;
        this.order = order;
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getOrder() {
        return order;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    // 왕 정보 출력 메서드
    public void printInfo() {
        System.out.println("이름: " + name + ", 즉위순서: " + order+"번째");
    }
}

// Main 클래스
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0; // 현재까지 저장된 왕의 개수
        int arraySize = 30; // 배열의 최대 크기
        King[] kings = new King[arraySize]; // King 객체를 담을 배열

        String name;
        int order;

        printMenu(); // 메뉴 메서드
        System.out.println();

        // 왕 입력 단계
        while (true) {
            System.out.print("\n메뉴 선택: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // 정보 입력
                    // 배열이 꽉 찼는지 먼저 확인
                    if (count >= kings.length) {
                        System.out.println("더 이상 입력할 수 없습니다. (최대 " + kings.length + "명)");
                    } else {
                        sc.nextLine();

                        System.out.print("왕의 이름: ");
                        name = sc.nextLine();

                        System.out.print("즉위 순서: ");
                        order = sc.nextInt();

                        kings[count++] = new King(name, order);
                        System.out.println("입력 완료!! (현재 " + count + "명)");
                    }
                    break;

                case 2: // 입력받은 정보 출력
                    System.out.println("=== 왕 목록 ===");
                    for (int i = 0; i < count; i++) {
                        System.out.print((i + 1) + ". ");
                        kings[i].printInfo();
                    }
                    System.out.println("총 " + count + "명");
                    break;

                case 3: // 메뉴 다시 보기
                    printMenu();
                    break;

                case 0: // 종료
                    System.out.println("프로그램을 종료합니다.");
                    sc.close();
                    return;
            }
        }
    }

    // 메뉴 출력 메서드
    public static void printMenu() {
        System.out.println("\n=== 왕 정보 입출력 시스템 ===");
        System.out.println("0. 프로그램 종료");
        System.out.println("1. 정보 입력");
        System.out.println("2. 입력받은 정보 출력");
        System.out.println("3. 메뉴 다시 보기");
        System.out.println("====================");
    }
}