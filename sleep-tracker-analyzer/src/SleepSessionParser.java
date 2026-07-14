import model.SleepingSession;
import model.SleepQuality;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleepSessionParser {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public static List<SleepingSession> parse(String filePath) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(filePath))) {
            return lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .map(SleepSessionParser::parseLine)
                    .collect(Collectors.toList());
        }
    }

    private static SleepingSession parseLine(String line) {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid line format: " + line);
        }

        LocalDateTime sleepTime = LocalDateTime.parse(parts[0].trim(), FORMATTER);
        LocalDateTime wakeUpTime = LocalDateTime.parse(parts[1].trim(), FORMATTER);
        SleepQuality quality = SleepQuality.fromString(parts[2].trim());

        return new SleepingSession(sleepTime, wakeUpTime, quality);
    }
}