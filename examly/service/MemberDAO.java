package examly.service;

import examly.entity.Member;
import examly.exceptions.MemberAlreadyExistsException;
import java.util.List;

public interface MemberDAO {
    boolean addMember(Member m) throws MemberAlreadyExistsException;
    Member getMemberById(int id);
    List<Member> getAllMembers();
    boolean updateMember(Member m);
    boolean deleteMember(int id);
}
