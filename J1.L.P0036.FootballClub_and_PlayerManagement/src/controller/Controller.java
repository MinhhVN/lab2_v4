/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;
/**
 *
 * @author Minh
 */
import bo.ClubsManager;
import bo.PlayersManager;
import java.util.List;
import models.Club;
import models.Player;
import tools.Acceptable;
import tools.Inputter;
import view.Menu;
import bo.ClubsManager;

public class Controller {

    private Menu menu;
    private ClubsManager clubs;
    private PlayersManager players;
    private Inputter input;

    public Controller() {
        menu = new Menu();
        clubs = new ClubsManager();
        // Tiêm đối tượng clubs vào players để phục vụ lấy tên khi Sort
        players = new PlayersManager(clubs);
        input = new Inputter();
    }

    public void start() {
        // Đóng gói menu bằng composition thay vì extends ArrayList
        menu.add("List of all clubs");
        menu.add("Add a new club");
        menu.add("Search for a club by ID");
        menu.add("Update a club by ID");
        menu.add("List of all clubs with budget <= input value");
        menu.add("List all players (Sorted by Club Name & Shirt Number)");
        menu.add("Search players by partial player name");
        menu.add("Add a new player");
        menu.add("Remove a player with ID");
        menu.add("Update a player with an ID");
        menu.add("List all players by a specific position");
        menu.add("Save data to files");
        menu.add("Load data from files");
        menu.add("Quit program");

        try {
            clubs.readFromFile();
            players.readFromFile();
        } catch (Exception e) {
            System.out.println("Load data failed on startup!");
        }

        while (true) {
            menu.showMenu();
            int choice = menu.getChoice();
            switch (choice) {
                case 1:
                    System.out.println(clubs.getTable(clubs.getAll()));
                    break;
                case 2:
                    addClub();
                    break;
                case 3:
                    searchClub();
                    break;
                case 4:
                    updateClub();
                    break;
                case 5:
                    filterClubByBudget();
                    break;
                case 6:
                    listSortedPlayers();
                    break;
                case 7:
                    searchPlayerByName();
                    break;
                case 8:
                    addPlayer();
                    break;
                case 9:
                    removePlayer();
                    break;
                case 10:
                    updatePlayer();
                    break;
                case 11:
                    searchPlayerByPosition();
                    break;
                case 12:
                    saveData();
                    break;
                case 13:
                    loadData();
                    break;
                case 14:
                    quitProgram();
                    break;
            }
        }
    }

    private void addClub() {
        try {
            // Ép buộc người dùng nhập đúng định dạng bằng Regex từ Acceptable
            String id = input.getString("Enter Club ID (CL-xxxx): ", "Invalid Format!", Acceptable.CLUB_ID);
            String name = input.getString("Enter Club Name: ", "Cannot be empty!", Acceptable.NOT_EMPTY);
            String sponsor = input.getString("Enter Sponsor Brand: ", "Cannot be empty!", Acceptable.NOT_EMPTY);
            double budget = input.getDouble("Enter Budget (Mil EUR): ", "Must be positive!", "Invalid Number", 0.1, Double.MAX_VALUE);

            if (clubs.add(new Club(id, name, sponsor, budget))) {
                System.out.println("Add club successfully!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchClub() {
        String id = input.getString("Enter Club ID: ", "Invalid Format", Acceptable.CLUB_ID);
        Club c = clubs.searchById(id);
        if (c == null) {
            System.out.println("This club does not exist!");
        } else {
            System.out.println(c.toString());
        }
    }

  private void updateClub() {
    try {
        // 1. Tìm club trong Manager
        String id = input.getString("Enter Club ID to update: ", "Invalid Format", Acceptable.CLUB_ID);
        Club c = clubs.searchById(id);
        if (c == null) {
            System.out.println("This club does not exist!");
            return;
        }

        // 2. NHẬP LIỆU: Controller đảm nhận việc gọi Inputter để lấy dữ liệu đúng chuẩn
        System.out.println("--- Leave blank if you don't want to change ---");
        
        // Đoạn code bạn hỏi nằm ở đây:
        String newName = input.getStringUpdate("New Name [" + c.getClubName() + "]: ", 
                            "Cannot be empty", Acceptable.NOT_EMPTY, c.getClubName());
        
        String newSponsor = input.getStringUpdate("New Sponsor [" + c.getSponsorBrand() + "]: ", 
                            "Cannot be empty", Acceptable.NOT_EMPTY, c.getSponsorBrand());
        
        double newBudget = input.getDoubleUpdate("New Budget [" + c.getBudget() + "]: ", 
                            "Must be positive", "Invalid", 0.1, Double.MAX_VALUE, c.getBudget());

        // 3. GÁN DỮ LIỆU: Sau khi Inputter đã kiểm tra xong (Regex, rỗng), 
        // bạn mới dùng setter đơn giản để cập nhật vào Model.
        c.setClubName(newName);
        c.setSponsorBrand(newSponsor);
        c.setBudget(newBudget);
        
        // 4. ĐÁNH DẤU: Đánh dấu dữ liệu đã bị thay đổi (Dirty Flag)
        clubs.setSaved(false);
        System.out.println("Update club successfully!");
        
    } catch (Exception e) {
        System.out.println("Update failed: " + e.getMessage());
    }
}

    private void filterClubByBudget() {
        double max = input.getDouble("Enter max budget: ", "Must be positive", "Invalid", 0.1, Double.MAX_VALUE);
        System.out.println(clubs.getTable(clubs.filterByBudget(max)));
    }

    private void listSortedPlayers() {
        players.sortByClubNameAndShirt();
        System.out.println(players.getTable(players.getAll()));
    }

    private void searchPlayerByName() {
        String name = input.getString("Enter partial name: ", "Cannot be empty", Acceptable.NOT_EMPTY);
        System.out.println(players.getTable(players.searchByName(name)));
    }

   private void addPlayer() {
        try {
            String id = input.getString("Enter Player ID (Pxxxx): ", "Invalid Format", Acceptable.PLAYER_ID);
            System.out.println(clubs.getTable(clubs.getAll()));
            String cId = input.getString("Enter existing Club ID (CL-xxxx): ", "Invalid Format", Acceptable.CLUB_ID);
            String name = input.getString("Enter Player Name: ", "Cannot be empty", Acceptable.NOT_EMPTY);
            // In danh sách gợi ý viết tắt Position từ Enum
            System.out.println(models.Position.getMenuDescription());
            models.Position chosenPos = null;
            while (chosenPos == null) {
                String posInput = input.getString("Enter Position: ", "Cannot be empty!", Acceptable.NOT_EMPTY);
                chosenPos = models.Position.fromString(posInput);
                if (chosenPos == null) {
                    System.out.println("Invalid position! Please try again.");
                }
            }
            String position = chosenPos.getFullName(); 
            int shirt = input.getInt("Enter Shirt Number (1-99): ", "Must be 1-99", "Invalid Number", 1, 99);
            if (players.add(new Player(id, cId, name, position, shirt))) {
                System.out.println("Add player successfully!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void removePlayer() {
        try {
            String id = input.getString("Enter Player ID to remove: ", "Invalid Format", Acceptable.PLAYER_ID);
            if (players.remove(id)) {
                System.out.println("Remove successfully!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void updatePlayer() {
        try {
            String id = input.getString("Enter Player ID to update: ", "Invalid Format", Acceptable.PLAYER_ID);
            Player p = players.searchById(id);
            if (p == null) {
                System.out.println("This player does not exist!");
                return;
            }
            System.out.println("--- Leave blank if you don't want to change ---");
            String newName = input.getStringUpdate("New Name [" + p.getPlayerName() + "]: ", "Cannot be empty", Acceptable.NOT_EMPTY, p.getPlayerName());
            System.out.println(models.Position.getMenuDescription());
            String newPos = p.getPosition(); // Mặc định là giữ nguyên vị trí cũ
            while (true) {
                String posInput = input.getStringUpdate("New Position [" + p.getPosition() + "]: ", "Invalid", Acceptable.NOT_EMPTY, p.getPosition());                
                // Nếu người dùng không nhập gì (bằng với chuỗi cũ), thoát vòng lặp
                if (posInput.equals(p.getPosition())) {
                    break;
                }           
                models.Position chosenPos = models.Position.fromString(posInput);
                if (chosenPos != null) {
                    newPos = chosenPos.getFullName(); // Lấy tên chuẩn
                    break;
                } else {
                    System.out.println("Invalid position! Please try again.");
                }
            }
            int newShirt = input.getIntUpdate("New Shirt [" + p.getShirtNumber() + "]: ", "Must be 1-99", "Invalid", 1, 99, p.getShirtNumber());
            // Xử lý edge-case khi cập nhật áo: Truyền p.getPlayerID() vào để loại trừ lỗi so sánh với chính mình
            if (newShirt != p.getShirtNumber() && players.isShirtNumberDuplicate(p.getClubID(), newShirt, p.getPlayerID())) {
                System.out.println("This shirt number already exists in this club!");
                return;
            }
            p.setPlayerName(newName);
            p.setPosition(newPos);
            p.setShirtNumber(newShirt);
            players.setSaved(false);
            System.out.println("Update player successfully!");
        } catch (Exception e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

   private void searchPlayerByPosition() {
        System.out.println(models.Position.getMenuDescription());
        String posInput = input.getString("Enter Position to search: ", "Cannot be empty!", Acceptable.NOT_EMPTY);
        models.Position chosenPos = models.Position.fromString(posInput);  
        if (chosenPos == null) {
            System.out.println("Invalid position!");
        } else {
            // Lấy fullname (goalkeeper) truyền vào hàm search cũ
            System.out.println(players.getTable(players.searchByPosition(chosenPos.getFullName())));
        }
    }

    private void saveData() {
        try {
            clubs.saveToFile();
            players.saveToFile();
            System.out.println("Save data successfully!");
        } catch (Exception e) {
            System.out.println("Save failed!");
        }
    }

    private void loadData() {
        try {
            clubs.readFromFile();
            players.readFromFile();
            System.out.println("Load data successfully!");
        } catch (Exception e) {
            // Nếu có 1 dòng lỗi trong file txt, nó sẽ ném lỗi tới đây và in ra chữ Load data failed
            System.out.println("Load data failed!");
        }
    }

    private void quitProgram() {
        // Kiểm tra trạng thái, nếu 1 trong 2 file chưa lưu thì hỏi ý kiến
        if (!clubs.isSaved() || !players.isSaved()) {
            if (menu.confirmYesNo("You have unsaved changes. Do you want to save before quitting? (Y/N): ")) {
                saveData();
            }
        }
        System.out.println("Goodbye!");
        System.exit(0);
    }
}
