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
     * 동일한 userID의 User가 이미 있는지 검사하는 메소드.
     *
     * @param  userID  검사할 이용자의 ID
     * @return 등록되어 있다면 true
     */
    public boolean containsUser(String userID)
    {
        return user.containsKey(userID);
    }

    /**
     * UserDB에 User객체 저장하는 메소드.
     *
     * @param  userID 저장할 key (이용자의 ID)
     * @param  user 저장할 User 객체
     */
    public void save(String userID, User user)
    {
        this.user.put(userID, user);
    }

}