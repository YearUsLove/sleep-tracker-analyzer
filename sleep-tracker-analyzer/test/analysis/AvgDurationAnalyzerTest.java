package analysis;

import model.SleepingSession;
import model.SleepQuality;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AvgDurationAnalyzerTest {
    private final AvgDurationAnalyzer analyzer = new AvgDurationAnalyzer();

    @Test
    void testAverageDuration() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD),   // 480 минут
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        SleepQuality.NORMAL)  // 480 минут
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(480.0, (Double) result.getValue(), 0.01);
    }

    @Test
    void testDifferentDuration() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD),   // 480 минут
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 0, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.NORMAL)  // 360 минут
        );

        SleepAnalysisResult result = analyzer.apply(sessions);
        assertEquals(420.0, (Double) result.getValue(), 0.01);
    }
}