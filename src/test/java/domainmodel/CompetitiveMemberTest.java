package domainmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompetitiveMemberTest {

    private static final LocalDate DATE = LocalDate.now().minusDays(1);
    private CompetitiveMember swimmer;

    @BeforeEach
    void setUp() {
        swimmer = new CompetitiveMember("Sara", "Svømmer", LocalDate.now().minusYears(15),
                List.of(SwimDiscipline.CRAWL));
    }

    @Test
    void firstTrainingTimeIsNewBest() {
        assertTrue(swimmer.addTrainingResult(new TrainingResult(DATE, 6500, SwimDiscipline.CRAWL)));
        assertEquals(6500, swimmer.getPersonalBest(SwimDiscipline.CRAWL));
    }

    @Test
    void fasterTimeIsNewBest() {
        swimmer.addTrainingResult(new TrainingResult(DATE, 6500, SwimDiscipline.CRAWL));

        assertTrue(swimmer.addTrainingResult(new TrainingResult(DATE, 6000, SwimDiscipline.CRAWL)));
        assertEquals(6000, swimmer.getPersonalBest(SwimDiscipline.CRAWL));
    }

    @Test
    void slowerTimeIsNotNewBest() {
        swimmer.addTrainingResult(new TrainingResult(DATE, 6000, SwimDiscipline.CRAWL));

        assertFalse(swimmer.addTrainingResult(new TrainingResult(DATE, 7000, SwimDiscipline.CRAWL)));
        assertEquals(6000, swimmer.getPersonalBest(SwimDiscipline.CRAWL));
    }

    @Test
    void trainingTimeInOtherDisciplineIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addTrainingResult(new TrainingResult(DATE, 6000, SwimDiscipline.BUTTERFLY)));
    }

    @Test
    void competitionResultInOtherDisciplineIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(new CompetitionResult("DM", DATE, SwimDiscipline.BUTTERFLY, 1, 6000)));
    }
}
