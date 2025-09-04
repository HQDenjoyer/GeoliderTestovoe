import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Collectors;

public class ResultWriter {
    
    public void printResults(List<Athlete> athletes) {
        System.out.println("Результаты жеребьёвки:");
        for (Athlete athlete : athletes) {
            System.out.println(athlete);
        }
    }

    public void writeResultsToFile(List<Athlete> athletes, String filePath) throws IOException {
        try {
            List<String> lines = athletes.stream()
                    .map(Athlete::toString)
                    .collect(Collectors.toList());
            
            Path path = Path.of(filePath);
            Files.write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            
            System.out.println("Результаты успешно записаны в файл: " + path.toAbsolutePath());
            
        } catch (IOException e) {
            System.err.println("Ошибка при записи в файл: " + e.getMessage());
            throw e;
        }
    }
}