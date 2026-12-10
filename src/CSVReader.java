import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public abstract class CSVReader {
    public boolean readFile(String filename) {
        boolean result = true;
        File file = new File(filename);
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!processLine(line)) {
                    result = false;
                    break;
                }
            }
            if (scanner.ioException() != null) {
                result = false;
            }
            scanner.close();
        } catch (IOException e) {
            e.printStackTrace();
            result = false;
        }
        return result;
    }
    protected abstract boolean processLine(String line);
}