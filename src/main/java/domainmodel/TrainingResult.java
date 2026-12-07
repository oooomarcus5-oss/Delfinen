package domainmodel;

import java.time.LocalDate;

public class TrainingResult {
    private final LocalDate date;
    private final int time;
    private final Svømmedisciplin discipline;

    public TrainingResult(LocalDate date, int time, Svømmedisciplin discipline) {
        if (time < 0) {
            throw new IllegalArgumentException("Time kan ikke være negativ");
        }
        if (time == 0) {
            throw new IllegalArgumentException("Time kan ikke være 0");
        }
        this.time = time;
        if (discipline == null) {
            throw new IllegalArgumentException("discipline kan ikke være null");
        } else {
            this.discipline = discipline;
        }
        if (date == null) {
            throw new IllegalArgumentException("Date kan ikke være null");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("dato'en må ikke være i fremtiden.");
        }
        this.date = date;

    }

    public LocalDate getDate() {
        return date;
    }

    public int getTime() {
        return time;
    }

    public Svømmedisciplin getDiscipline() {
        return discipline;
    }
}