import java.time.*;

/**
 * NewLibMS : 도서관 대출 시스템을 제어하는 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.12.08.)
 */
public class NewLibMS
{
    private UserDB userDB;
    private LoanDB loanDB;
    private BookDB bookDB;
    private ReturnDB returnDB;

    /**
     * NewLibMS클래스의 객체 생성자
     *
     */
    public NewLibMS()
    {
        this.userDB = new UserDB();
        this.loanDB = new LoanDB();
        this.bookDB = new BookDB();
        this.returnDB = new ReturnDB();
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

        if (book != null && user != null) {
            book.display();
            user.display();
        } else if (book == null && user != null) {
            System.out.println("책 정보를 찾을 수 없습니다.");
            return;
        } else if (book != null && user == null) {
            System.out.println("이용자 정보를 찾을 수 없습니다.");
            return;
        } else {
            System.out.println("이용자 및 책 정보를 찾을 수 없습니다.");
            return;
        }

        boolean resultBook = book.isOnLoan();
        boolean resultUser = user.canBorrow();

        if (resultBook == true && resultUser == false) {
            System.out.println("해당 책은 현재 대출 중이며, 이용자의 최대 대출 가능 권수를 초과하여 대출이 불가능합니다.");
            return;
        } else if (resultBook == false && resultUser == false) {
            System.out.println("이용자의 최대 대출 가능 권수를 초과하여 추가 대출이 불가능합니다.");
            return;
        } else if (resultBook == true && resultUser == true) {
            System.out.println("해당 책은 현재 대출 중이므로 대출할 수 없습니다.");
            return;
        }

        Reservation reservation = book.getReservationData();
        boolean resultReserver = false;
        if (reservation != null) {
            resultReserver = reservation.checkReserver(user);
            reservation.display();
        }

        if (reservation != null && resultReserver == false) {
            System.out.println("해당 책은 다른 이용자가 예약한 책이므로 대출할 수 없습니다.");
            return;
        }

        if (reservation != null) {
            reservation.unlink();
        }

        Loan loan = new Loan(user, book);
        loan.display();
        loanDB.save(bookID, loan);
    }

    /**
     * 신규 User를 등록하는 메소드.
     *
     * @param   userID  등록할 이용자의 ID(학번)
     * @return  name  등록할 이용자의 이름
     */
    public void registerNewBorrower(String userID, String name)
    {
        if (userID == null) {
            System.out.println("이용자ID가 입력되지 않았습니다.");
            return;
        }else if (name == null) {
            System.out.println("이름이 입력되지 않았습니다.");
            return;
        }else {
            boolean result = userDB.containsUser(userID);
            if (result == true) {
                System.out.println("이미 등록된 이용자입니다.");
                return;
            }
            else {
                User user = new User(userID, name);
                userDB.save(userID, user);
                user.display();
            }
        }
    }

    /**
     * 신규 Book을 등록하는 메소드.
     *
     * @param bookID 등록할 책의 등록번호 (숫자 형태의 문자열)
     * @param title  책 제목
     * @param author 저자
     */
    public void registerNewBook(String bookID, String title, String author)
    {
        if (bookID == null) {
            System.out.println("책ID가 입력되지 않았습니다.");
            return;
        } else if (title == null) {
            System.out.println("제목이 입력되지 않았습니다.");
            return;
        } else if (author == null) {
            System.out.println("저자가 입력되지 않았습니다.");
            return;
        } else {
            boolean result = bookDB.containsBook(bookID);
            if (result) {
                System.out.println("이미 등록된 책입니다.");
                return;
            } else {
                Book book = new Book(bookID, title, author);
                bookDB.save(book);
                book.display();
            }
        }
    }

    /**
     * 대출한 책을 1권 반납하고, 반납데이터를 저장하는 메소드.
     *
     * @param  bookID  반납할 책의 ID
     */
    public void returnBook(String bookID)
    {
        Book book = bookDB.search(bookID);

        if (book == null) {
            System.out.println("책 정보를 찾을 수 없습니다.");
            return;
        }else {
            book.display();

            Loan loan = book.getLoanData();

            if (loan == null) {
                System.out.println("현재 대출 중인 책이 아닙니다.");
                return;
            }else {
                loan.display();

                ReturnInfo info = new ReturnInfo(loan);
                loan.unlink();
                returnDB.save(info);
                loanDB.removeLoan(bookID);

                Reservation reservation = book.getReservationData();
                if (reservation != null) {
                    LocalDate today = LocalDate.now();
                    reservation.setHoldUntil(today.plusDays(3));
                    System.out.println("해당 책은 예약된 책입니다.");
                    reservation.display();
                }

                System.out.println("반납이 완료되었습니다.");
            }
        }
    }

    /**
     * 대출 가능한 도서 목록을 bookID순으로 화면에 출력하는 메소드.
     *
     */
    public void displayBooksForLoan()
    {
        boolean resultBooks = bookDB.checkBooks();
        if (resultBooks == false) {
            System.out.println("시스템에 등록된 책이 없습니다.");
            return;
        }

        bookDB.removeExpired(LocalDate.now());
        int count = bookDB.displayAvailable();

        if (count == 0) {
            System.out.println("현재 대출 가능한 도서가 없습니다.");
        } else {
            System.out.println("대출 가능 도서 : " + count + "권");
        }
    }

    /**
     * 대출 중인 도서 목록을 bookID순으로 화면에 출력하는 메소드.
     *
     */
    public void displayBooksOnLoan()
    {
        boolean resultBooks = bookDB.checkBooks();
        if (resultBooks == false) {
            System.out.println("시스템에 등록된 책이 없습니다.");
            return;
        }

        int count = bookDB.displayOnLoan();
        
        if (count == 0) {
            System.out.println("현재 대출 중인 도서가 없습니다.");
        } else {
            System.out.println("대출중인 도서 : " + count + "권");
        }
    }
    
    /**
     * 대출 중인 책을 예약하는 메소드.
     *
     * @param  userID  예약하는 이용자의 학번
     * @param  bookID  예약할 책의 등록번호
     */
    public void reserveBook(String userID, String bookID)
    {
        bookDB.removeExpired(LocalDate.now());

        Book book = bookDB.search(bookID);
        User user = userDB.search(userID);

        if (book != null && user != null) {
            book.display();
            user.display();
        } else if (book == null && user != null) {
            System.out.println("책 정보를 찾을 수 없습니다.");
            return;
        } else if (book != null && user == null) {
            System.out.println("이용자 정보를 찾을 수 없습니다.");
            return;
        } else {
            System.out.println("이용자 및 책 정보를 찾을 수 없습니다.");
            return;
        }

        boolean resultBook = book.isOnLoan();
        if (resultBook == false) {
            System.out.println("현재 대출 가능한 도서이므로 예약이 불가능합니다.");
            return;
        }

        Loan loan = book.getLoanData();
        boolean resultBorrower = loan.isBorrower(user);
        if (resultBorrower == true) {
            System.out.println("이용자 본인이 대출 중인 도서는 예약할 수 없습니다.");
            return;
        }

        boolean resultReserved = book.isReserved();
        boolean resultUser = user.canReserve();

        if (resultReserved == false && resultUser == false) {
            System.out.println("최대 예약 가능 권수를 초과하여 추가 예약이 불가능합니다.");
        } else if (resultReserved == true && resultUser == true) {
            System.out.println("이미 예약된 도서이므로 예약이 불가능합니다.");
        } else if (resultReserved == true && resultUser == false) {
            System.out.println("이미 예약된 도서이며, 최대 예약 가능 권수도 초과하여 예약이 불가능합니다.");
        } else {
            Reservation newReservation = new Reservation(user, book, LocalDate.now());
            newReservation.display();
        }
    }
}