package analysis;

import model.Chronotype;
import model.SleepingSession;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ChronotypeAnalyzer
        implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final LocalTime LARK_SLEEP_DEADLINE = LocalTime.of(22, 0);
    private static final LocalTime LARK_WAKE_DEADLINE = LocalTime.of(7, 0);
    private static final LocalTime OWL_SLEEP_START = LocalTime.of(23, 0);
    private static final LocalTime OWL_WAKE_START = LocalTime.of(9, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult(
                    "Хронотип пользователя",
                    Chronotype.DOVE.getDisplayName()
            );
        }

        // Только ночные сессии (дневные игнорируются по ТЗ)
        List<SleepingSession> nightSessions = sessions.stream()
                .filter(SleepingSession::isNightSession)
                .collect(Collectors.toList());

        if (nightSessions.isEmpty()) {
            return new SleepAnalysisResult(
                    "Хронотип пользователя",
                    Chronotype.DOVE.getDisplayName()
            );
        }

        Map<Chronotype, Long> chronotypeCounts = nightSessions.stream()
                .map(this::classifySession)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        Chronotype dominant = findDominantChronotype(chronotypeCounts);

        return new SleepAnalysisResult(
                "Хронотип пользователя",
                dominant.getDisplayName()
        );
    }

    private Chronotype classifySession(SleepingSession session) {
        LocalTime sleepTime = session.getSleepTime().toLocalTime();
        LocalTime wakeUpTime = session.getWakeUpTime().toLocalTime();

        boolean isOwl = sleepTime.isAfter(OWL_SLEEP_START) &&
                wakeUpTime.isAfter(OWL_WAKE_START);
        boolean isLark = sleepTime.isBefore(LARK_SLEEP_DEADLINE) &&
                wakeUpTime.isBefore(LARK_WAKE_DEADLINE);

        if (isOwl) {
            return Chronotype.OWL;
        } else if (isLark) {
            return Chronotype.LARK;
        } else {
            return Chronotype.DOVE;
        }
    }

    private Chronotype findDominantChronotype(Map<Chronotype, Long> counts) {
        long owlCount = counts.getOrDefault(Chronotype.OWL, 0L);
        long larkCount = counts.getOrDefault(Chronotype.LARK, 0L);

        if (owlCount > larkCount) {
            return Chronotype.OWL;
        } else if (larkCount > owlCount) {
            return Chronotype.LARK;
        } else {
            return Chronotype.DOVE;
        }
    }
}