package domainmodel;

import datasource.FileHandler;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    MemberCollection collection = new MemberCollection();
    FileHandler filehandler = new FileHandler("Members.csv");

    private boolean changed;

    public void addMember(String firstName, String lastName, LocalDate birthday, MembershipType membershipType, ActivityForm activityForm) {
        collection.addMember(firstName, lastName, birthday, membershipType, activityForm);
        changed = true;
    }

    public void addCompetitiveMember(String firstName, String lastName, LocalDate birthday, List<Svømmedisciplin> disciplines) {
        collection.addCompetitiveMember(firstName, lastName, birthday, disciplines);
        changed = true;
    }

    public ArrayList<Member> getMembers() {
        return collection.getMembers();
    }
    public ArrayList<Member> getUnpaidMembers() {
        return collection.getUnpaidMembers();
    }
    public double calculateExpectedIncome() {
        return collection.calculateExpectedIncome();
    }
    public ArrayList<CompetitiveMember> getJuniorMembers(){
        return collection.getJuniorMembers();
    }
    public ArrayList<CompetitiveMember> getSeniorMembers(){
        return collection.getSeniorMembers();
    }

    public boolean registerPayment(int memberId) {
        boolean found = collection.registerPayment(memberId);
        if (found){
            changed = true;
        }
        return found;
    }

    public boolean saveMembersIfChanged() throws FileNotFoundException {
        if(!changed){
            return false;
        }
        filehandler.saveMembers(collection.getMembers());
        changed = false;
        return true;
    }
    public int loadMembers() throws FileNotFoundException {
        ArrayList<Member> members = filehandler.loadMembers();
        for(Member member : members){
            collection.addMember(member);
        }
        return members.size();
    }
    public int getSkippedLineCount(){
        return filehandler.getSkippedLineCount();
    }

}
