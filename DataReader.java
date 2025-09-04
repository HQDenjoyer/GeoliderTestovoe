import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class DataReader {

    public List<Athlete> readAthletesFromFile(String filePath) throws IOException {
        return Files.lines(Path.of(filePath))
                .map(this::parseLine)
                .collect(Collectors.toList());
    }

    private Athlete parseLine(String line) {
        String[] parts = line.split(",");
        if (parts.length != 2) {
            throw new RuntimeException("Invalid line format: " + line);
        }
        String fullName = parts[0].trim();
        String team = parts[1].trim();
        return new Athlete(fullName, team);
    }
}