
/**
 * Book : 도서관이 소장한 책의 정보를 나타내는 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.12.13.)
 */
public class Book implements Comparable<Book>
{
    private String title;
    private String author;
    private String bookID;
    private Loan loanData;
    private Reservation reservation;
    
    /**
     * Book 클래스의 객체 생성자
     * 
     * @param  bookID  책의 등록번호
     * @param  title  책의 제목
     * @param  author  책의 저자
     */
    public Book(String bookID, String title, String author)
    {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.loanData = null;
        this.reservation = null;
    }

    /**
     * 해당 책이 대출중인지 검사하는 메소드.
     *
     * @return 대출 불가능하면 false, 대출이 가능하면 true
     */
    public boolean isOnLoan()
    {
        return this.loanData == null;
    }

    /**
     * 책의 정보(등록번호, 제목, 저자)를 출력하는 메소드.
     *
     */
    public void display()
    {
        System.out.println("책 정보 [등록번호 : " + bookID + ", 제목 : " + title + ", 저자 : " + author + "]");
    }

    /**
     * 대출 정보(loan)를 이 책에게 연결하는 메소드.
     *
     * @param  loan 연결할 대출 정보
     */
    public void linkLoan(Loan loan)
    {
        this.loanData = loan;
    }

    /**
     * 책의 등록번호를 기준으로 다른 책과의 순서를 비교하는 메소드.
     *
     * @param  other  비교할 책
     * @return  이 책이 앞이면 -1, 같으면 0, 뒤면 1
     */
    public int compareTo(Book other) {
        if (this.bookID.equals(other.bookID)) {
            return 0;
        }else if (Integer.parseInt(this.bookID) < Integer.parseInt(other.bookID)){
            return -1;
        }else {
            return 1;
        }
    }

    /**
     * 책객체의 등록번호가 같은지 비료하는 메소드.
     *
     * @param  obj  비교할 책객체
     * @return 같다면 true, 다르면 false
     */
    public boolean equals(Object obj) {
        Book other = (Book) obj;

        if (this.bookID.equals(other.bookID)) {
            return true;
        }else {
            return false;
        }
    }

    /**
     * 반납 시 Loan객체와 연결된 링크를 해제하는 메소드.
     *
     * @param  loan  해제할 Loan 객체
     */
    public void unlinkLoan(Loan loan)
    {
        if (this.loanData == loan) {
            this.loanData = null;
        }
    }

    /**
     * 현재 연결된 Loan객체를 반환해주는 메소드.
     *
     * @return  대출 중이면 연결된 Loan객체, 아니라면 null
     */
    public Loan getLoanData()
    {
        return loanData;
    }

    /**
     * 해당 책이 예약되어 있는지 검사하는 메소드.
     *
     * @return 예약되어 있으면 true
     */
    public boolean isReserved()
    {
        return this.reservation != null;
    }

    /**
     * 예약 정보(reservation)를 이 책에게 연결하는 메소드.
     *
     * @param  reservation 연결할 예약 정보
     */
    public void linkReservation(Reservation reservation)
    {
        this.reservation = reservation;
    }

    /**
     * 현재 연결된 Reservation객체를 반환해주는 메소드.
     *
     * @return  예약되어 있으면 연결된 Reservation객체, 아니라면 null
     */
    public Reservation getReservationData()
    {
        return reservation;
    }

    /**
     * Reservation객체와 연결된 링크를 해제하는 메소드.
     *
     * @param  reservation 해제할 Reservation 객체
     */
    public void unlinkReservation(Reservation reservation)
    {
        if (this.reservation == reservation) {
            this.reservation = null;
        }
    }
}