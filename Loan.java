import java.util.*;
import java.time.*;

/**
 * Loan : 한 이용자가 한 권의 책을 빌린 대출 기록을 나타내는 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.12.13.)
 */
public class Loan
{
    private LocalDate loanDate;
    private LocalDate dueDate;
    private User borrower;
    private Book borrowedBook;

    /**
     * Loan 클래스의 객체 생성자
     * 
     * @param  user  대출하는 이용자
     * @param  book  대출할 책
     */
    public Loan(User user, Book book)
    {
        this.borrower = user;
        this.borrowedBook = book;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
        
        user.linkLoan(this);
        book.linkLoan(this);
    }

    /**
     * 대출 정보(대출일, 반납 예정일)와 책, 이용자 정보를 화면에 표시하는 메소드.
     *
     */
    public void display()
    {
        System.out.println("대출일 : " + loanDate + ", 반납 예정일 : " + dueDate);
        
        borrowedBook.display();
        borrower.display();
    }

    /**
     * 반납 시 Book, User 객체와의 링크를 해제하는 메소드.
     */
    public void unlink()
    {
        borrowedBook.unlinkLoan(this);
        borrower.unlinkLoan(this);
    }
    
    /**
     * 주어진 이용자가 이 대출의 대출자인지 검사하는 메소드.
     *
     * @param user 검사할 이용자
     * @return 대출자 본인이면 true
     */
    public boolean isBorrower(User user)
    {
        return this.borrower == user;
    }
}