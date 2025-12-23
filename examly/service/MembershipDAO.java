package examly.service;

import java.util.List;
import examly.entity.Member;
import examly.entity.Membership;

public interface MembershipDAO {

    boolean addMembership(Membership m);

    List<Membership> getAllMemberships();
    List<Member> getActiveMembers();
    List<Member> getExpiredMembers();
}
