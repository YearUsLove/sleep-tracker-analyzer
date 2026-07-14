package analysis;

import model.SleepingSession;
import model.SleepQuality;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BadQualitySessionsAnalyzerTest {
    private final BadQualitySessionsAnalyzer analyzer = new BadQualitySessionsAnalyzer();

    @Test
    void testBadQualitySessions() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 15),
                        LocalDateTime.of(2025, 10, 2, 8, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 8, 0),
                        SleepQuality.NORMAL),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 23, 30),
                        LocalDateTime.of(2025, 10, 4, 6, 20),
                        SleepQuality.BAD)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(1L, result.getValue());
    }

    @Test
    void testNoBadQualitySessions() {
        List<SleepingSession> sessions = Collections.singletonList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 15),
                        LocalDateTime.of(2025, 10, 2, 8, 0),
                        SleepQuality.GOOD)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(0L, result.getValue());
    }
}