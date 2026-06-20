package view;
/**
 *
 * @author Minh
 */
import java.util.ArrayList;
import java.util.List;
import tools.Inputter;

public class Menu {

    // Dùng thuộc tính đại diện thay vì đi kế thừa ArrayList (nhu lab1)
    private List<String> options;

    public Menu() {
        this.options = new ArrayList<>();
    }

    // Hàm add này giúp giữ nguyên khả năng gọi menu.add("...") bên Controller
    public void add(String option) {
        this.options.add(option);
    }

    public void showMenu() {
        System.out.println("================= EEL Management System =================");
        for (int i = 0; i < this.options.size(); i++) {
            System.out.println((i + 1) + ". " + this.options.get(i));
        }
        System.out.println("=========================================================");
    }

    public boolean confirmYesNo(String welcome) {
        Inputter input = new Inputter();
        // Tận dụng lại class Inputter với Regex [YNyn] để bắt buộc nhập đúng định dạng
        String result = input.getString(welcome, "Just Y or N", "[YNyn]");
        return result.equalsIgnoreCase("Y");
    }

    public int getChoice() {
        Inputter input = new Inputter();
        return input.getInt("Enter your choice: ", "Out of range!", "Invalid number!", 1, this.options.size());
    }
}

