package model;

import java.time.LocalDateTime;
import java.time.Duration;

public class SleepingSession {
    private final LocalDateTime sleepTime;
    private final LocalDateTime wakeUpTime;
    private final SleepQuality quality;

    public SleepingSession(LocalDateTime sleepTime, LocalDateTime wakeUpTime, SleepQuality quality) {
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
}