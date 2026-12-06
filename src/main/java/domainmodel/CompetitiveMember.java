package domainmodel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompetitiveMember extends Member {
    private List<Svømmedisciplin> disciplines;
    private List<TrainingResult> trainingResults = new ArrayList<>();

    public CompetitiveMember(String firstName, String lastName, LocalDate birthday,
                             List<Svømmedisciplin> disciplines) {
        super(firstName, lastName, birthday, MembershipType.ACTIVE, ActivityForm.COMPETITIVE);
        setDisciplines(disciplines);
    }

    public void setDisciplines(List<Svømmedisciplin> disciplines) {
        if (disciplines == null || disciplines.isEmpty()) {
            throw new IllegalArgumentException("En konkurrencesvømmer skal have mindst én disciplin.");
        }
        this.disciplines = new ArrayList<>(disciplines);
    }

    public List<Svømmedisciplin> getDisciplines() {
        return new ArrayList<>(disciplines);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nDiscipliner: " + disciplines;
    }

    public List<TrainingResult> getTrainingResults(){
        List<TrainingResult> resultCopy = new ArrayList<>(trainingResults);
        return resultCopy;
    }
}