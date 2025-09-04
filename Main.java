import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataReader reader = new DataReader();
        DrawService drawService = new DrawService();
        ResultWriter writer = new ResultWriter();

        String inputFile = "data/input_data.txt"; // В инпут файл добавил свои записи для проверки. Если будете проверять тестовое на своих входных данных, положите их в папку data в корневой папке программы, измените в переменной inputFile на "data/ваше_название.txt"
        String outputFile = "data/output_data.txt";

        try {
            List<Athlete> athletes = reader.readAthletesFromFile(inputFile);
            System.out.println("Прочитано спортсменов: " + athletes.size());

            List<Athlete> drawResult = drawService.conductDraw(athletes);

            writer.printResults(drawResult);
            
            writer.writeResultsToFile(drawResult, outputFile);

        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("Ошибка при жеребьёвке: " + e.getMessage());
        }
    }
}