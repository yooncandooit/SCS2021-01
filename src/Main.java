import java.util.*;

class Book {
    // field
    String title;
    String author;

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    Book() { } // 기본 생성자

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

// Main 클래스
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0; // 현재까지 저장된 책의 개수
        int arraySize = 10; // 배열의 최대 크기
        Book[] book = new Book[arraySize]; // Book 객체 2개를 담을 '배열' 선언
        String title;
        String author;

        while (true) {
            // 배열이 꽉 찼는지 먼저 확인
            if (count >= book.length) {
                System.out.println("책장이 꽉 찼습니다. (최대 " + book.length + "권)");
                break;
            }

            System.out.println("제목 (종료하려면 '끝'): ");
            title = sc.nextLine();

            if (title.equals("끝")) {
                System.out.println("입력 끝~~");
                break;
            }
            System.out.println("저자: ");
            author = sc.nextLine();

            book[count++] = new Book(title, author);
        }


        System.out.println("\n--- 책 목록 출력 ---");

        // 실제 저장된 개수인 count 만큼만 출력
        for (int i = 0; i < count; i++) {
            System.out.println(book[i].getTitle() + " / " + book[i].getAuthor());
        }


        System.out.println("\n책 제목으로 저자 검색: ");
        title = sc.nextLine();

        boolean found = false; // 찾았는지 여부를 저장할 변수

        for (int i = 0; i < count; i++) {
            if (book[i].getTitle().equals(title)) {
                System.out.println("저자: " + book[i].getAuthor());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("해당 제목의 책을 찾지 못했습니다.");
        }

        sc.close();
    }
}
