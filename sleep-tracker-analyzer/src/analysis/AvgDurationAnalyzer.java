package analysis;

import model.SleepingSession;
import java.util.List;
import java.util.function.Function;

public class AvgDurationAnalyzer
        implements Function<List<SleepingSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        double avgDuration = sessions.stream()
                .mapToLong(SleepingSession::getDurationMinutes)
                .average()
                .orElse(0.0);
        return new SleepAnalysisResult(
                "Средняя продолжительность сессии (минут)",
                Math.round(avgDuration * 10.0) / 10.0
        );
    }
}