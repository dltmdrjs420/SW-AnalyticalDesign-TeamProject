
/**
 * NewLibMS : 도서관 대출 시스템을 제어하는 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.11.23.)
 */
public class NewLibMS
{
    private UserDB userDB;
    private LoanDB loanDB;
    private BookDB bookDB;

    /**
     * NewLibMS클래스의 객체 생성자
     *
     */
    public NewLibMS()
    {
        this.userDB = new UserDB();
        this.loanDB = new LoanDB();
        this.bookDB = new BookDB();
    }

    /**
     * 책의 대출을 처리하는 메소드.
     *
     * @param  bookID 대출할 책의 등록번호
     * @param  userID 대출하는 이용자의 학번
     */
    public void borrowBook(String bookID, String userID)
    {
        Book book = bookDB.search(bookID);
        User user = userDB.search(userID);
        
        if((book == null) && (user != null)){
            System.out.println("책 정보를 찾을 수 없습니다.");
            exitSystem();
        }
        else if((book != null) && (user == null)){
            System.out.println("이용자 정보를 찾을 수 없습니다.");
            exitSystem();
        }
        else if((book == null) && (user == null)){
            System.out.println("이용자 및 책 정보를 찾을 수 없습니다.");
            exitSystem();
        }
        else{
            book.display();
            user.display();
        }
        
        if (book.isOnLoan()){
            System.out.println("오류 : 이미 대출 중인 책입니다.");
            return;
        }
        
        if (user.canBorrow()){
            System.out.println("오류 : 3권이상 대출할 수 없습니다.");
        }
        System.out.println("대출 가능합니다.");
        
        Loan loan = new Loan(user, book);
        loan.display();
        loanDB.save(bookID, loan);
        System.out.print("대출이 완료되었습니다.");
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void regiserNewBorrower(String userID, String name)
    {

    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void regiserNewBook(String bookID, String title, String author)
    {

    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void returnBook(String bookID)
    {

    }

    /**
     * 오류가 발생할 시 시스템을 종료하는 메소드.
     *
     */
    public void exitSystem()
    {
        System.exit(0);
    }
}