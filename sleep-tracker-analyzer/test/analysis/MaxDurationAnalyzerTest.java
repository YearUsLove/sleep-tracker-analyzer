package analysis;

import model.SleepingSession;
import model.SleepQuality;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MaxDurationAnalyzerTest {
    private final MaxDurationAnalyzer analyzer = new MaxDurationAnalyzer();

    @Test
    void testMaxDuration() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 15),
                        LocalDateTime.of(2025, 10, 2, 8, 0),
                        SleepQuality.GOOD),   // 585 минут
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 14, 30),
                        LocalDateTime.of(2025, 10, 3, 15, 20),
                        SleepQuality.NORMAL)  // 50 минут
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(585L, result.getValue());
    }

    @Test
    void testSingleSession() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 30),
                        LocalDateTime.of(2025, 10, 2, 6, 20),
                        SleepQuality.BAD)
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(410L, result.getValue());
    }
}