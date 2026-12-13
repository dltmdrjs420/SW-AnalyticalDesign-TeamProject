import java.util.*;

/**
 * ReturnDB : 반납 기록 (ReturnInfo)를 저장하는 DB
 *
 * @author (2022320001 이승건)
 * @version (2026.11.29.)
 */
public class ReturnDB
{
    private ArrayList<ReturnInfo> returnDB;

    /**
     * ReturnDB 클래스의 객체 생성자
     */
    public ReturnDB()
    {
        this.returnDB = new ArrayList<>();
    }

    /**
     * 반납기록을 저장하는 메소드.
     *
     * @param info 저장할 ReturnInfo 객체
     */
    public void save(ReturnInfo info)
    {
        returnDB.add(info);
    }
}