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
import models.Player;

public class PlayersFile {
    private final String fileName = "src/fileio/players.txt";

    /**
     * Đọc toàn bộ danh sách cầu thủ từ file players.txt
     * return List<Player> Danh sách cầu thủ đọc được từ file
     * throws Exception Các ngoại lệ xảy ra khi đọc file hoặc dữ liệu không hợp lệ
     */
    public List<Player> loadData() throws Exception {
        List<Player> players = new ArrayList<>();
        File file = new File(fileName);
        
        // Nếu file không tồn tại, trả về danh sách rỗng ban đầu
        if (!file.exists()) {
            return players; // Không có file thì trả về list rỗng để hệ thống khởi tạo mới
        }
        
        // Đọc tất cả các dòng từ file sử dụng mã hóa UTF-8
        List<String> lines = Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
        
        for (String line : lines) {
            // Bỏ qua các dòng trống hoặc chỉ có khoảng trắng
            if (line.trim().isEmpty()) {
                continue;
            }
            
            // Tách dữ liệu bằng dấu phẩy
            String[] arr = line.split(",");
            
            // Một dòng dữ liệu hợp lệ phải có đúng 5 trường thông tin
            if (arr.length == 5) {
                String playerID = arr[0].trim();
                String clubID = arr[1].trim();
                String playerName = arr[2].trim();
                String position = arr[3].trim();
                int shirtNumber = Integer.parseInt(arr[4].trim());
                
                // Khởi tạo đối tượng Player (hàm khởi tạo này có thể ném ra Exception nếu vi phạm các ràng buộc dữ liệu)
                Player player = new Player(playerID, clubID, playerName, position, shirtNumber);
                
                // Thêm cầu thủ vào danh sách tổng
                players.add(player);
            }
        }
        return players;
    }

    public void saveData(List<Player> players) throws Exception {
        List<String> lines = new ArrayList<>();
        
        // Duyệt qua từng cầu thủ để chuyển đổi thành chuỗi văn bản định dạng CSV bằng hàm toString()
        for (Player p : players) {
            lines.add(p.toString());
        }
        
        // Thực hiện ghi toàn bộ danh sách chuỗi văn bản xuống file vật lý
        Files.write(new File(fileName).toPath(), lines, StandardCharsets.UTF_8);
    }
}