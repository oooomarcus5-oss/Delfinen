package domainmodel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MemberCollection {
    private ArrayList<Member> members;

    public MemberCollection() {
        members = new ArrayList<>();
    }

    public void addMember(String firstName, String lastName, LocalDate birthday,
                          MembershipType membershipType, ActivityForm activityForm) {
        if (activityForm == ActivityForm.COMPETITIVE) {
            throw new IllegalArgumentException("En konkurrencesvømmer skal oprettes med mindst én disciplin.");
        }
        Member member = new Member(firstName, lastName, birthday, membershipType, activityForm);
        members.add(member);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public ArrayList<Member> getUnpaidMembers() {
        ArrayList<Member> unpaid = new ArrayList<>();
        for (Member m : members) {
            if (!m.isPaid()) {
                unpaid.add(m);
            }
        }
        return unpaid;
    }
    public ArrayList<CompetitiveMember> getJuniorMembers(){
        ArrayList<CompetitiveMember> juniorMembers = new ArrayList<>();
        for (Member m : members){
            if (m instanceof CompetitiveMember competitiveMember && competitiveMember.isJunior(LocalDate.now())){
                juniorMembers.add(competitiveMember);
            }
        }
        return juniorMembers;
    }

    public ArrayList<CompetitiveMember> getSeniorMembers(){
        ArrayList<CompetitiveMember> seniorMembers = new ArrayList<>();
        for (Member m : members){
            if (m instanceof CompetitiveMember competitiveMember && !competitiveMember.isJunior(LocalDate.now())){
                seniorMembers.add(competitiveMember);
            }
        }
        return seniorMembers;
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
    public Member getMemberById(int memberId) {
        for (Member m : members) {
            if (m.getMemberId() == memberId) {
                return m;
            }
        }
        return null;
    }

    public List<CompetitiveMember> getTopSwimmers(List<CompetitiveMember> group, Svømmedisciplin discipline, int limit) {
        List<CompetitiveMember> withTime = new ArrayList<>();
        for (CompetitiveMember member : group) {
            if (member.getBestTrainingResult(discipline) != null) {
                withTime.add(member);
            }
        }
        withTime.sort(Comparator.comparingInt(member -> member.getBestTrainingResult(discipline).getTime()));
        if (withTime.size() > limit) {
            return new ArrayList<>(withTime.subList(0, limit));
        }
        return withTime;
    }
}
