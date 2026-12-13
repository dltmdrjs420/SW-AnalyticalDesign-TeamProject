import java.util.*;

/**
 * User : 도서관 이용자의 정보를 나타내는 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.12.13.)
 */
public class User
{
    private String name;
    private String userID;
    private ArrayList<Loan> loanData;
    private ArrayList<Reservation> reservationData;
    
    /**
     * User 클래스의 객체 생성자
     * 
     * @param  userID  이용자의 학번
     * @param  name  이용자의 이름
     */
    public User(String userID, String name)
    {
        this.userID = userID;
        this.name = name;
        this.loanData = new ArrayList<>();
        this.reservationData = new ArrayList<>();
    }

    /**
     * 이용자의 정보(학번, 이름, 현재 대출 권수)를 출력하는 메소드.
     *
     */
    public void display()
    {
        System.out.println("이용자 정보 [학번 : " + userID + ", 이름 : " + name + ", 대출 중인 권수 : " + loanData.size() + "권]");
    }

    /**
     * 추가로 대출이 가능한지 검사하는 메소드.
     *
     * @return 대출중인 책이 3권 미만이면 true
     */
    public boolean canBorrow()
    {
        return loanData.size() < 3;
    }

    /**
     * 대출 정보(loan)를 이 이용자에게 연결하는 메소드
     *
     * @param  loan 연결할 대출 정보
     */
    public void linkLoan(Loan loan)
    {
        loanData.add(loan);
    }

    /**
     * 반납 시 Loan객체와 연결된 링크를 해제하는 메소드.
     *
     * @param loan 해제할 Loan 객체
     */
    public void unlinkLoan(Loan loan)
    {
        loanData.remove(loan);
    }
    
    /**
     * 예약 정보(reservation)를 이 이용자에게 연결하는 메소드.
     *
     * @param  reservation  연결할 예약 정보
     */
    public void linkReservation(Reservation reservation)
    {
        reservationData.add(reservation);
    }
    
    /**
     * 추가로 예약이 가능한지 검사하는 메소드.
     *
     * @return 예약 중인 책이 3권 미만이면 true
     */
    public boolean canReserve()
    {
        return reservationData.size() < 3;
    }
    
    /**
     * Reservation객체와 연결된 링크를 해제하는 메소드.
     *
     * @param  reservation 해제할 Reservation 객체
     */
    public void unlinkReservation(Reservation reservation)
    {
        reservationData.remove(reservation);
    }
}