import java.util.*;

/**
 * ReturnInfo : 한 이용자가 한 권의 책을 반납한 기록을 나타내는 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.11.29.)
 */
public class ReturnInfo
{
    private Date returnDate;
    private Loan loan;

    /**
     * ReturnInfo클래스의 객체 생성자
     *
     * @param loan 반납되는 Loan 객체
     */
    public ReturnInfo(Loan loan)
    {
        this.loan = loan;
        this.returnDate = new Date();
    }
}