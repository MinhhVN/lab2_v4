package validator;
/**
 *
 * @author Minh
 */
import java.util.List;
import models.Player;

public class PlayersValid {

   public static void checkDuplicateID(String id, List<Player> list) throws Exception {
    for (Player p : list) {
        if (p.getPlayerID().equalsIgnoreCase(id)) {
            throw new Exception("This player ID already exists!");
        }
    }
}
    // 3 tham số giải quyết triệt để lỗi báo trùng khi Update
    public static boolean isShirtNumberDuplicate(List<Player> list, String clubID, int shirtNumber, String currentPlayerID) {
        for (Player p : list) {
            // Điều kiện 1: Phát hiện có người cùng CLB và cùng số áo
            if (p.getClubID().equalsIgnoreCase(clubID) && p.getShirtNumber() == shirtNumber) {
                // Điều kiện 2: Kiểm tra xem người bị trùng đó có phải là chính mình (lúc Update) không?
                // Nếu currentPlayerID được truyền vào (khác null) và khớp với người đang xét -> Bỏ qua
                if (currentPlayerID != null && p.getPlayerID().equalsIgnoreCase(currentPlayerID)) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }
}
    
