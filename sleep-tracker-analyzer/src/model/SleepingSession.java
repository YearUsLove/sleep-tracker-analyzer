package model;

import java.time.LocalDateTime;
import java.time.Duration;
import java.time.LocalTime;

public class SleepingSession {
    private static final LocalTime NIGHT_START = LocalTime.of(0, 0);
    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);
    private static final LocalTime NOON = LocalTime.of(12, 0);

    private final LocalDateTime sleepTime;
    private final LocalDateTime wakeUpTime;
    private final SleepQuality quality;

    public SleepingSession(LocalDateTime sleepTime,
                           LocalDateTime wakeUpTime,
                           SleepQuality quality) {
        if (sleepTime == null || wakeUpTime == null || quality == null) {
            throw new IllegalArgumentException("Parameters cannot be null");
        }
        if (wakeUpTime.isBefore(sleepTime)) {
            throw new IllegalArgumentException("Wake up time must be after sleep time");
        }
        this.sleepTime = sleepTime;
        this.wakeUpTime = wakeUpTime;
        this.quality = quality;
    }

    public LocalDateTime getSleepTime() {
        return sleepTime;
    }

    public LocalDateTime getWakeUpTime() {
        return wakeUpTime;
    }

    public SleepQuality getQuality() {
        return quality;
    }

    public long getDurationMinutes() {
        return Duration.between(sleepTime, wakeUpTime).toMinutes();
    }

    public boolean isNightSession() {
        LocalTime sleep = sleepTime.toLocalTime();
        LocalTime wake = wakeUpTime.toLocalTime();
        boolean crossesMidnight = !sleepTime.toLocalDate().equals(wakeUpTime.toLocalDate());

        // Если сессия пересекает полночь — точно ночная
        if (crossesMidnight) {
            return true;
        }

        // Если начало сна до 6:00 — это ночная сессия (лёг ночью)
        if (sleep.isBefore(NIGHT_END)) {
            return true;
        }

        // Если начало после полудня, а конец до 6:00 — короткий ночной сон
        if (sleep.isAfter(NOON) && wake.isBefore(NIGHT_END)) {
            return true;
        }

        // Всё остальное — дневные сессии
        return false;
    }
}