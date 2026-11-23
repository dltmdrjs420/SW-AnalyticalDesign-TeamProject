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
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    //public Loan searchActiveLoan(String bookID)
    //{

    //}

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void updateLoan(String bookID)
    {

    }

}