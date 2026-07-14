package analysis;

import model.SleepingSession;
import model.SleepQuality;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TotalSessionsAnalyzerTest {
    private final TotalSessionsAnalyzer analyzer = new TotalSessionsAnalyzer();

    @Test
    void testMultipleSessions() {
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
        assertEquals(2, result.getValue());
    }

    @Test
    void testEmptyList() {
        List<SleepingSession> sessions = Collections.emptyList();

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(0, result.getValue());
    }
}