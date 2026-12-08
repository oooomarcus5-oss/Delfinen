package domainmodel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompetitiveMember extends Member {
    private List<SwimDiscipline> disciplines;
    private List<TrainingResult> trainingResults = new ArrayList<>();
    private List<CompetitionResult> competitionResults = new ArrayList<>();

    public CompetitiveMember(String firstName, String lastName, LocalDate birthday,
                             List<SwimDiscipline> disciplines) {
        super(firstName, lastName, birthday, MembershipType.ACTIVE, ActivityForm.COMPETITIVE);
        setDisciplines(disciplines);
    }
    public CompetitiveMember(String firstName, String lastName, LocalDate birthday, List<SwimDiscipline> disciplines, int memberId) {
        super(firstName, lastName, birthday,
                MembershipType.ACTIVE, ActivityForm.COMPETITIVE, memberId);
        setDisciplines(disciplines);
    }

    public void setDisciplines(List<SwimDiscipline> disciplines) {
        if (disciplines == null || disciplines.isEmpty()) {
            throw new IllegalArgumentException("En konkurrencesvømmer skal have mindst én disciplin.");
        }
        this.disciplines = new ArrayList<>(disciplines);
    }

    public List<SwimDiscipline> getDisciplines() {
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
    // Returnerer true, hvis tiden er en ny bedste tid i disciplinen
    public boolean addTrainingResult(TrainingResult trainingResult){
        if(trainingResult == null){
            throw new IllegalArgumentException("Result er tom");
        }
        if(!disciplines.contains(trainingResult.getDiscipline())){
            throw new IllegalArgumentException("Svømmeren er ikke aktiv i disciplinen " + trainingResult.getDiscipline());
        }
        Integer previousBest = getPersonalBest(trainingResult.getDiscipline());
        trainingResults.add(trainingResult);
        return previousBest == null || trainingResult.getTime() < previousBest;
    }
    public Integer getPersonalBest(SwimDiscipline discipline){
        Integer bestTime = null;
        for(TrainingResult result : trainingResults){
            if(result.getDiscipline() == discipline){
                if(bestTime == null){
                    bestTime = result.getTime();
                }
                else if(result.getTime() < bestTime){
                    bestTime = result.getTime();
                }
            }
        }
        return bestTime;
    }

    public List<CompetitionResult> getCompetitionResults() {
        return new ArrayList<>(competitionResults);
    }

    public void addCompetitionResult(CompetitionResult competitionResult) {
        if (competitionResult == null) {
            throw new IllegalArgumentException("Resultatet er tomt");
        }
        if (!disciplines.contains(competitionResult.getDiscipline())) {
            throw new IllegalArgumentException("Svømmeren er ikke aktiv i disciplinen " + competitionResult.getDiscipline());
        }
        competitionResults.add(competitionResult);
    }

    public TrainingResult getBestTrainingResult(SwimDiscipline discipline) {
        if (!disciplines.contains(discipline)) {
            return null;
        }
        TrainingResult best = null;
        for (TrainingResult result : trainingResults) {
            if (result.getDiscipline() == discipline) {
                if (best == null || result.getTime() < best.getTime()) {
                    best = result;
                }
            }
        }
        return best;
    }
}
