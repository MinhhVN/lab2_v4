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
import models.Club;
import fileio.ClubsFile;
import validator.ClubsValid;
import java.util.ArrayList;
import java.util.List;
// Triển khai IManager với T được thay thế bằng Club
public class ClubsManager implements IManager<Club> {

    private List<Club> list;
    private ClubsFile fileManager;
    private boolean saved;

    public ClubsManager() {
        list = new ArrayList<>();
        fileManager = new ClubsFile();
        saved = true; // Mặc định khi mới khởi tạo là dữ liệu đang đồng bộ
    }

    @Override
    public List<Club> getAll() {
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

    @Override
    public void readFromFile() throws Exception {
        list.clear();
        list.addAll(fileManager.loadData());
        saved = true; // Đọc xong thì bật true (đã đồng bộ)
    }

    @Override
    public void saveToFile() throws Exception {
        fileManager.saveData(list);
        saved = true; // Lưu xong thì bật true
    }

    @Override
    public Club searchById(String id) {
        for (Club c : list) {
            // So sánh không phân biệt hoa thường để tránh lỗi người dùng gõ sai case
            if (c.getClubID().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null; // Không tìm thấy trả về null
    }

    @Override
public boolean add(Club club) throws Exception {
    
    if (isIdExist(club.getClubID())) {
        throw new Exception("This club ID already exists!");
    }
    
    list.add(club);
    saved = false; 
    return true;
}


private boolean isIdExist(String id) {
    for (Club c : list) {
        if (c.getClubID().equalsIgnoreCase(id)) {
            return true;
        }
    }
    return false;
}
    // Hàm nghiệp vụ riêng biệt của ClubsManager
    public List<Club> filterByBudget(double maxBudget) {
        List<Club> result = new ArrayList<>();
        for (Club c : list) {
            if (c.getBudget() <= maxBudget) {
                result.add(c);
            }
        }
        return result;
    }
    @Override
    public String getTable(List<Club> data) {
        if (data == null || data.isEmpty()) {
            return "No clubs found.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s | %-25s | %-15s | %-10s\n", "Club ID", "Club Name", "Sponsor", "Budget"));
        sb.append("-----------------------------------------------------------------------\n");
        for (Club c : data) {
            sb.append(String.format("%-10s | %-25s | %-15s | %.1f\n", c.getClubID(), c.getClubName(), c.getSponsorBrand(), c.getBudget()));
        }
        return sb.toString();
    }
}