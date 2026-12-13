import java.time.*;

/**
 * Reservation : 한 이용자가 대출 중인 책 한권을 예약한 기록을 나타내는 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.12.13.)
 */
public class Reservation
{
    private LocalDate reserveDate;
    private LocalDate holdUntil;
    private User reserver;
    private Book reservedBook;

    /**
     * Reservation 클래스의 객체 생성자
     *
     * @param  user 예약하는 이용자
     * @param  book 예약할 책
     * @param  reserveDate 예약일
     */
    public Reservation(User user, Book book, LocalDate reserveDate)
    {
        this.reserver = user;
        this.reservedBook = book;
        this.reserveDate = reserveDate;
        this.holdUntil = null;

        user.linkReservation(this);
        book.linkReservation(this);
    }

    /**
     * 예약 보관 기한(3일)이 만료되었는지 검사하는 메소드.
     *
     * @param  today 오늘 날짜
     * @return 보관 기한이 지났으면 true
     */
    public boolean isExpired(LocalDate today)
    {
        if (holdUntil == null) {
            return false;
        }
        
        return today.isAfter(holdUntil);
    }
    
    /**
     * 주어진 이용자가 이 예약의 예약자인지 검사하는 메소드.
     *
     * @param  user 검사할 이용자
     * @return 예약자 본인이면 true
     */
    public boolean checkReserver(User user)
    {
        return this.reserver == user;
    }
    
    /**
     * 예약 정보(예약일, 보관 만료일)와 책, 예약자 정보를 화면에 출력하는 메소드.
     */
    public void display()
    {
        if (holdUntil == null) {
            System.out.println("예약일 : " + reserveDate);
        } else {
            System.out.println("예약일 : " + reserveDate + ", 보관 만료일 : " + holdUntil);
        }

        reservedBook.display();
        reserver.display();
    }
    
    /**
     * Book, User 객체와의 링크를 해제하는 메소드.
     */
    public void unlink()
    {
        reservedBook.unlinkReservation(this);
        reserver.unlinkReservation(this);
    }
    
    /**
     * 예약 도서의 보관 만료일을 설정하는 메소드.
     *
     * @param  holdUntil  보관 만료일
     */
    public void setHoldUntil(LocalDate holdUntil)
    {
        this.holdUntil = holdUntil;
    }
}