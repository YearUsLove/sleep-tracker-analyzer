package analysis;

import model.SleepingSession;
import java.util.List;
import java.util.function.Function;

public class MinDurationAnalyzer
        implements Function<List<SleepingSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        long minDuration = sessions.stream()
                .mapToLong(SleepingSession::getDurationMinutes)
                .min()
                .orElse(0);
        return new SleepAnalysisResult(
                "Минимальная продолжительность сессии (минут)",
                minDuration
        );
    }
}