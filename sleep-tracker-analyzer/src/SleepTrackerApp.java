import analysis.*;
import model.SleepingSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class SleepTrackerApp {
    private final List<Function<List<SleepingSession>, SleepAnalysisResult>> analyzers;

    public SleepTrackerApp() {
        this.analyzers = Arrays.asList(
                new TotalSessionsAnalyzer(),
                new MinDurationAnalyzer(),
                new MaxDurationAnalyzer(),
                new AvgDurationAnalyzer(),
                new BadQualitySessionsAnalyzer(),
                new SleeplessNightsAnalyzer(),
                new ChronotypeAnalyzer()
        );
    }

    public void run(String filePath) {
        try {
            List<SleepingSession> sessions = SleepSessionParser.parse(filePath);

            System.out.println("=== Анализ сна ===");
            System.out.println("Загружено сессий: " + sessions.size());
            System.out.println();

            for (Function<List<SleepingSession>, SleepAnalysisResult> analyzer : analyzers) {
                SleepAnalysisResult result = analyzer.apply(sessions);
                System.out.println(result);
            }

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка в формате данных: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Использование: java SleepTrackerApp <путь_к_файлу>");
            System.exit(1);
        }

        SleepTrackerApp app = new SleepTrackerApp();
        app.run(args[0]);
    }
}