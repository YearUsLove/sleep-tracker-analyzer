package analysis;

import model.SleepingSession;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SleeplessNightsAnalyzer
        implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final LocalTime NOON = LocalTime.of(12, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Количество бессонных ночей", 0);
        }

        LocalDate startDate = getNightDate(sessions.get(0).getSleepTime());
        LocalDate endDate = getNightDate(sessions.get(sessions.size() - 1).getWakeUpTime());

        List<LocalDate> nightsWithSleep = sessions.stream()
                .filter(SleepingSession::isNightSession)
                .map(session -> getNightDate(session.getSleepTime()))
                .distinct()
                .collect(Collectors.toList());

        long totalNights = startDate.datesUntil(endDate.plusDays(1)).count();
        long sleeplessNights = totalNights - nightsWithSleep.size();

        return new SleepAnalysisResult(
                "Количество бессонных ночей",
                Math.max(0, sleeplessNights)
        );
    }

    private LocalDate getNightDate(LocalDateTime dateTime) {
        LocalTime time = dateTime.toLocalTime();
        LocalDate date = dateTime.toLocalDate();

        if (time.isBefore(NOON)) {
            return date.minusDays(1);
        }
        return date;
    }
}