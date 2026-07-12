package analysis;

import model.SleepingSession;
import java.util.List;
import java.util.function.Function;

public class MaxDurationAnalyzer
        implements Function<List<SleepingSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        long maxDuration = sessions.stream()
                .mapToLong(SleepingSession::getDurationMinutes)
                .max()
                .orElse(0);
        return new SleepAnalysisResult(
                "Максимальная продолжительность сессии (минут)",
                maxDuration
        );
    }
}