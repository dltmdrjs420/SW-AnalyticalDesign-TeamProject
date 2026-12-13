import java.util.*;

/**
 * LoanDB : 대출 기록(Loan)들을 저장하는 DB 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.11.23.)
 */
public class LoanDB
{
    private HashMap<String, Loan> loan;

    /**
     * LoanDB클래스의 객체 생성자
     *
     */
    public LoanDB()
    {
        loan = new HashMap<>();
    }

    /**
     * 대출 정보를 DB에 저장하는 메소드.
     *
     * @param  bookID 대출된 도서의 ID (Key)
     * @param  loan  저장할 대출객체
     */
    public void save(String bookID, Loan loan)
    {
        this.loan.put(bookID, loan);
    }

    /**
     * 반납이 완료된 Loan객체를 제거하는 메소드.
     *
     * @param bookID 반납된 책 ID
     */
    public void removeLoan(String bookID)
    {
        loan.remove(bookID);
    }

}