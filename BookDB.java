import java.util.*;

/**
 * BookDB : 소장된 도서(Book)들을 저장하고 검색하는 DB 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.12.08.)
 */
public class BookDB
{
    private TreeSet<Book> book;

    /**
     * BookDB클래스의 객체 생성자
     *
     */
    public BookDB()
    {
        book = new TreeSet<>();
    }

    /**
     * 책 등록번호로 책을 찾는 메소드.
     *
     * @param  bookID  찾을 책의 등록번호
     * @return 찾은 책, 없으면 null
     */
    public Book search(String bookID)
    {
        Book key = new Book(bookID, null, null);
        for (Book b : book){
            if(b.equals(key)){
                return b;
            }
        }
        return null;
    }

    /**
     * 동일한 bookID의 Book객체가 있는지 검사하는 메소드.
     *
     * @param  bookID  검사할 책의 등록번호
     * @return 등록되어 있다면 true
     */
    public boolean containsBook(String bookID)
    {
        return search(bookID) != null;
    }

    /**
     * BookDB에 Book객체를 저장하는 메소드. (bookID 순으로 자동 정렬됨.)
     *
     * @param  book  저장할 Book객체
     */
    public void save(Book book)
    {
        this.book.add(book);
    }

    /**
     * 대출 가능한 Book객체의 목록을 bookID 순으로 화면에 출력하는 메소드.
     *
     * @return   출력한 Book객체의 수
     */
    public int displayAvailable()
    {
        int count = 0;
        Iterator<Book> it = book.iterator();
        while(it.hasNext()){
            Book book = it.next();
            boolean result = book.isOnLoan();
            if (result == false){
                book.display();
                count++;
            }
        }
        return count;
    }

    /**
     * 대출중인 Book객체의 목록을 bookID 순으로 화면에 출력하는 메소드.
     *
     * @return   출력한 Book객체의 수
     */
    public int displayOnLoan()
    {
        int count = 0;
        Iterator<Book> it = book.iterator();
        while(it.hasNext()){
            Book book = it.next();
            boolean result = book.isOnLoan();
            if (result == true){
                book.display();
                count++;
            }
        }   
        return count;
    }
}