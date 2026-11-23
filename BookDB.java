import java.util.*;

/**
 * BookDB : 소장된 도서(Book)들을 저장하고 검색하는 DB 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.11.23.)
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
        Book found = new Book(bookID, "", "");
        for (Book b : book){
            if (b.compareTo(found) == 0){
                return b;
            }
        }
        return null;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    //public boolean containsBook(String bookID)
    //{

    //}

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void save(Book book)
    {

    }
}