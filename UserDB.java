import java.util.*;

/**
 * UserDB : 등록된 이용자(User)들을 저장하고 검색하는 DB 클래스
 *
 * @author (2022320001 이승건)
 * @version (2026.11.23.)
 */
public class UserDB
{
    private HashMap<String, User> user;

    /**
     * UserDB클래스의 객체 생성자
     *
     */
    public UserDB()
    {
        user = new HashMap<>();
    }

    /**
     * 이용자 학번으로 이용자를 찾는 메소드.
     *
     * @param  userID  찾을 이용자의 학번
     * @return 찾은 이용자, 없다면 null
     */
    public User search(String userID)
    {
        return user.get(userID);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    //public boolean containsUser(String userID)
    //{

    //}

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void save(User user)
    {

    }

}