package domainmodel;

import java.time.LocalDate;

public class CompetitionResult {

private String competitionName;
private LocalDate date;
private Svømmedisciplin discipline;
private  int placement;
private double time;         // i sekunder, mulighed B

public CompetitionResult(String competitionName, LocalDate date,Svømmedisciplin discipline,int placement,double time) {
    this.competitionName = competitionName;
    this.date = date;
    this.discipline = discipline;
    this.placement = placement;
    this.time = time;
}

@Override
public String toString() {
    return competitionName + " - " + date + " - " + discipline + " - Placering: " + placement + " - Tid: " + time;
}
}