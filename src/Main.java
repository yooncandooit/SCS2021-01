class Book {
	//field
	String title, author;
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
	Book(){ } // 기본 생성자를 만들어야 오류 X
	Book(String title, String author){
		this.title = title;
		this.author = author;
	}
}
public class Main {

	public static void main(String[] args) {
		Book book = new Book("Demian", "H.Hesse");
		
		System.out.println(book.getTitle()+" "+book.getAuthor());

	}

}
