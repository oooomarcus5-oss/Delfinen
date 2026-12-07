package domainmodel;

import java.time.LocalDate;

public class CompetitionResult {

    private final String competitionName;
    private final LocalDate date;
    private final Svømmedisciplin discipline;
    private final int placement;
    private final int time;         // i hundrededele af et sekund (1:05,32 = 6532)

    public CompetitionResult(String competitionName, LocalDate date, Svømmedisciplin discipline, int placement, int time) {
        if (competitionName == null || competitionName.isBlank()) {
            throw new IllegalArgumentException("Stævnets navn må ikke være tomt");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date kan ikke være null");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datoen må ikke være i fremtiden.");
        }
        if (discipline == null) {
            throw new IllegalArgumentException("Discipline kan ikke være null");
        }
        if (placement <= 0) {
            throw new IllegalArgumentException("Placering skal være 1 eller højere");
        }
        if (time <= 0) {
            throw new IllegalArgumentException("Tiden skal være større end 0");
        }
        this.competitionName = competitionName;
        this.date = date;
        this.discipline = discipline;
        this.placement = placement;
        this.time = time;
    }

    public String getCompetitionName() {
        return competitionName;
    }

    public LocalDate getDate() {
        return date;
    }

    public Svømmedisciplin getDiscipline() {
        return discipline;
    }

    public int getPlacement() {
        return placement;
    }

    public int getTime() {
        return time;
    }

    @Override
    public String toString() {
        return competitionName + " - " + date + " - " + discipline + " - Placering: " + placement + " - Tid: " + time;
    }
}
