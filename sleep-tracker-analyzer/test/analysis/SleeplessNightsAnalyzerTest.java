package analysis;

import model.SleepingSession;
import model.SleepQuality;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SleeplessNightsAnalyzerTest {
    private final SleeplessNightsAnalyzer analyzer = new SleeplessNightsAnalyzer();

    @Test
    void testAllNightsCovered() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 15),
                        LocalDateTime.of(2025, 10, 2, 8, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 8, 0),
                        SleepQuality.NORMAL)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(0L, result.getValue());
    }

    @Test
    void testSleeplessNight() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 15),
                        LocalDateTime.of(2025, 10, 2, 8, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        LocalDateTime.of(2025, 10, 3, 11, 0),
                        SleepQuality.NORMAL)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(1L, result.getValue());
    }

    @Test
    void testPartialNightCovered() {
        List<SleepingSession> sessions = Collections.singletonList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 3, 0),
                        SleepQuality.BAD)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(0L, result.getValue());
    }

    @Test
    void testEarlyMorningSleep() {
        List<SleepingSession> sessions = Collections.singletonList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 2, 0),
                        LocalDateTime.of(2025, 10, 1, 7, 0),
                        SleepQuality.NORMAL)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(0L, result.getValue());
    }
}