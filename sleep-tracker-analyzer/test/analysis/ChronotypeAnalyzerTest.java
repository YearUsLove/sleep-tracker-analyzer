package analysis;

import model.Chronotype;
import model.SleepingSession;
import model.SleepQuality;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ChronotypeAnalyzerTest {
    private final ChronotypeAnalyzer analyzer = new ChronotypeAnalyzer();

    @Test
    void testOwlChronotype() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 30),
                        LocalDateTime.of(2025, 10, 2, 10, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 0, 0),
                        LocalDateTime.of(2025, 10, 2, 9, 30),
                        SleepQuality.NORMAL)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(Chronotype.OWL.getDisplayName(), result.getValue());
    }

    @Test
    void testLarkChronotype() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 0),
                        LocalDateTime.of(2025, 10, 2, 5, 30),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 21, 30),
                        LocalDateTime.of(2025, 10, 3, 6, 0),
                        SleepQuality.NORMAL)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(Chronotype.LARK.getDisplayName(), result.getValue());
    }

    @Test
    void testDoveChronotype() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 30),
                        LocalDateTime.of(2025, 10, 2, 7, 30),
                        SleepQuality.GOOD)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(Chronotype.DOVE.getDisplayName(), result.getValue());
    }

    @Test
    void testMixedChronotype() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD),     // Жаворонок
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 30),
                        LocalDateTime.of(2025, 10, 3, 10, 0),
                        SleepQuality.NORMAL),   // Сова
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 22, 30),
                        LocalDateTime.of(2025, 10, 4, 7, 30),
                        SleepQuality.BAD)       // Голубь
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(Chronotype.DOVE.getDisplayName(), result.getValue());
    }
}