/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 /*
 * package bo;
 */
package bo;
/**
 *
 * @author Minh
 */
import models.Player;
import fileio.PlayersFile;
import validator.PlayersValid;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PlayersManager implements IManager<Player> {

    private List<Player> list;
    private PlayersFile fileManager;
    private ClubsManager clubManager;
    private boolean saved;

    public PlayersManager(ClubsManager clubManager) {
        this.clubManager = clubManager;
        this.list = new ArrayList<>();
        fileManager = new PlayersFile();
        saved = true;
    }

    @Override
    public List<Player> getAll() {
        return list;
    }

    @Override
    public boolean isSaved() {
        return saved;
    }

    @Override
    public void setSaved(boolean status) {
        this.saved = status;
    }
    // Nạp file cần danh sách Club để đối chiếu mã CLB
    @Override
    public void readFromFile() throws Exception {
        list.clear();
        list.addAll(fileManager.loadData());
        saved = true;
    }

    @Override
    public void saveToFile() throws Exception {
        fileManager.saveData(list);
        saved = true;
    }

    @Override
    public Player searchById(String id) {
        for (Player p : list) {
            if (p.getPlayerID().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // Cần tham số currentPlayerID để bỏ qua chính cầu thủ đang được cập nhật, tránh lỗi trùng lặp logic
    public boolean isShirtNumberDuplicate(String clubID, int shirtNumber, String currentPlayerID) {
        return PlayersValid.isShirtNumberDuplicate(list, clubID, shirtNumber, currentPlayerID);
    }

    @Override
    public boolean add(Player player) throws Exception {
        
        if (clubManager == null || clubManager.searchById(player.getClubID()) == null) {
            throw new Exception("This club does not exist!");
        }
   
        PlayersValid.checkDuplicateID(player.getPlayerID(), this.list);
     
        if (PlayersValid.isShirtNumberDuplicate(this.list, player.getClubID(), player.getShirtNumber(), null)) {
            throw new Exception("This shirt number already exists in this club!");
        }
        
        list.add(player);
        this.saved = false;
        return true;
    }

    public boolean remove(String id) throws Exception {
        Player p = searchById(id);
        if (p == null) {
            throw new Exception("This player does not exist!");
        }
        list.remove(p);
        saved = false;
        return true;
    }

    public List<Player> searchByName(String partialName) {
        List<Player> result = new ArrayList<>();
        for (Player p : list) {
            // Ép cả 2 bên về chữ thường (toLowerCase) để tìm kiếm Partial match không phân biệt hoa/thường
            if (p.getPlayerName().toLowerCase().contains(partialName.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

   public List<Player> searchByPosition(String positionInput) {
        List<Player> result = new ArrayList<>();
        
        // Chuyển chuỗi thô của người dùng nhập vào thành Enum chuẩn
        models.Position posEnum = models.Position.fromString(positionInput);
        
        // Nếu người dùng nhập sai hoàn toàn, trả về list rỗng luôn
        if (posEnum == null) {
            return result;
        }

        // Lấy tên đầy đủ chuẩn hóa để đi so sánh dữ liệu (Ví dụ: "Goalkeeper")
        String targetPosition = posEnum.getFullName();

        for (Player p : list) {
            // So sánh không phân biệt hoa thường với dữ liệu trong danh sách cầu thủ
            if (p.getPosition().equalsIgnoreCase(targetPosition)) {
                result.add(p);
            }
        }
        return result;
    }
    public void sortByClubNameAndShirt() {
        Collections.sort(list, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                String cName1 = clubManager.searchById(p1.getClubID()).getClubName();
                String cName2 = clubManager.searchById(p2.getClubID()).getClubName();
                int nameCompare = cName1.compareToIgnoreCase(cName2);
                if (nameCompare != 0) {
                    return nameCompare;
                }
                return Integer.compare(p1.getShirtNumber(), p2.getShirtNumber());
            }
        });
    }

    @Override
    public String getTable(List<Player> data) {
        if (data == null || data.isEmpty()) {
            return "No players found.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s | %-10s | %-25s | %-15s | %-5s\n", "Player ID", "Club ID", "Player Name", "Position", "Shirt"));
        sb.append("----------------------------------------------------------------------------\n");
        for (Player p : data) {
            sb.append(String.format("%-10s | %-10s | %-25s | %-15s | %-5d\n", p.getPlayerID(), p.getClubID(), p.getPlayerName(), p.getPosition(), p.getShirtNumber()));
        }
        return sb.toString();
    }
}