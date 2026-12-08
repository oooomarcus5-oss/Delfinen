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

    public void addCompetitiveMember(String firstName, String lastName, LocalDate birthday, List<SwimDiscipline> disciplines) {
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
        filehandler.saveTrainingResults(collection.getMembers());
        filehandler.saveCompetitionResults(collection.getMembers());
        changed = false;
        return true;
    }
    public int loadMembers() throws FileNotFoundException {
        ArrayList<Member> members = filehandler.loadMembers();
        for(Member member : members){
            collection.addMember(member);
        }
        filehandler.loadTrainingResults(collection.getMembers());
        filehandler.loadCompetitionResults(collection.getMembers());
        return members.size();
    }
    public int getSkippedLineCount(){
        return filehandler.getSkippedLineCount();
    }

    // Returnerer true, hvis tiden er en ny bedste tid
    public boolean registerTrainingResult(int memberId, TrainingResult result){
        CompetitiveMember competitiveMember = getCompetitiveMember(memberId);
        boolean newBest = competitiveMember.addTrainingResult(result);
        changed = true;
        return newBest;
    }

    public Integer getPersonalBest(int memberId, SwimDiscipline discipline) {
        return getCompetitiveMember(memberId).getPersonalBest(discipline);
    }
    public void registerCompetitionResult(int memberId, CompetitionResult result) {
        CompetitiveMember competitiveMember = getCompetitiveMember(memberId);
        competitiveMember.addCompetitionResult(result);
        changed = true;
    }

    public List<CompetitionResult> getCompetitionResults(int memberId) {
        return getCompetitiveMember(memberId).getCompetitionResults();
    }

    private CompetitiveMember getCompetitiveMember(int memberId) {
        Member m = collection.getMemberById(memberId);
        if (m == null) {
            throw new IllegalArgumentException("Kan ikke finde medlem med nummer " + memberId);
        }
        if (!(m instanceof CompetitiveMember competitiveMember)) {
            throw new IllegalArgumentException("Medlemmet er ikke konkurrencesvømmer");
        }
        return competitiveMember;
    }
    public CompetitiveMember findCompetitiveMember(int memberId) {
        return getCompetitiveMember(memberId);
    }
    public List<CompetitiveMember> getTop5Juniors(SwimDiscipline discipline) {
        return collection.getTopSwimmers(collection.getJuniorMembers(), discipline, 5);
    }

    public List<CompetitiveMember> getTop5Seniors(SwimDiscipline discipline) {
        return collection.getTopSwimmers(collection.getSeniorMembers(), discipline, 5);
    }

    public List<CompetitiveMember> getCompetitiveMembersWithResults() {
        List<CompetitiveMember> result = new ArrayList<>();

        for (Member member : collection.getMembers()) {
            if (member instanceof CompetitiveMember competitive) {
                result.add(competitive);
            }
        }

        return result;
    }

}
