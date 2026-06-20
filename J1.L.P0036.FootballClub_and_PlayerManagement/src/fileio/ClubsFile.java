package fileio;
/**
 *
 * @author Minh
 */
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import models.Club;

public class ClubsFile {

    private String fileName = "src/fileio/clubs.txt";

    public ClubsFile() {
    }

    public List<Club> loadData() throws Exception {
        List<Club> clubs = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) return clubs;

        List<String> lines = Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
        if (lines != null) {
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] arr = line.split(",");
                if (arr.length == 4) {
                    clubs.add(new Club(arr[0].trim(), arr[1].trim(), arr[2].trim(), Double.parseDouble(arr[3].trim())));
                }
            }
        }
        return clubs;
    }

    public void saveData(List<Club> clubs) throws Exception {
        List<String> lines = new ArrayList<>();
        for (Club c : clubs) {
            lines.add(c.toString());
        }
        Files.write(new File(fileName).toPath(), lines, StandardCharsets.UTF_8);
    }
}