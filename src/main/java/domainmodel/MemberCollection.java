package domainmodel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MemberCollection {
    private ArrayList<Member> members;

    public MemberCollection() {
        members = new ArrayList<>();
    }

    public void addMember(String firstName, String lastName, LocalDate birthday) {
        Member member = new Member(firstName, lastName, birthday);
        members.add(member);
    }

    public void addCompetitiveMember(String firstName, String lastName, LocalDate birthday,
                                     List<Svømmedisciplin> disciplines) {
        CompetitiveMember member = new CompetitiveMember(firstName, lastName, birthday, disciplines);
        members.add(member);
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public double calculateExpectedIncome() {
        double sum = 0;
        for (Member m : members) {
            sum += m.getAnnualFee();
        }
        return sum;
    }

    public boolean registerPayment(int memberId) {
        for (Member m : members) {
            if (m.getMemberId() == memberId) {
                m.setPaid(true);
                return true;
            }
        }
        return false;
    }
}