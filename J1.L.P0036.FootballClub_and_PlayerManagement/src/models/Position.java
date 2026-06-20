package models;
/**
 *
 * @author Minh
 */
public enum Position {
    //  Định nghĩa các hằng số với cặp (fullname, viết tắt, id )
    GOALKEEPER("Goalkeeper", "GK", "1"),
    DEFENDER("Defender", "DF", "2"),
    MIDFIELDER("Midfielder", "MF", "3"),
    FORWARD("Forward", "FW", "4"),
    WINGER("Winger", "W", "5");

    private final String fullName;
    private final String abbreviation;
    private final String numberStr;

  // Hàm khởi tạo nội bộ của Enum, gán sẵn các giá trị tương ứng cho từng vị trí
    Position(String fullName, String abbreviation, String numberStr) {
        this.fullName = fullName;
        this.abbreviation = abbreviation;
        this.numberStr = numberStr;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    /**
     * Hàm quan trọng
     * Chấp nhận: Số (1,2..), Viết tắt (GK, DF..), hoặc Tên đầy đủ (Goalkeeper..)
     */
    public static Position fromString(String input) {
        if (input == null || input.trim().isEmpty()) {
            return null;
        }
        // Ép về viết hoa và xóa khoảng trắng thừa để so sánh chính xác (Case-insensitive)
        String searchStr = input.trim().toUpperCase();

        for (Position p : Position.values()) {
            // Kiểm tra xem chuỗi nhập vào có khớp với bất kỳ thuộc tính nào của Enum không
            if (p.numberStr.equals(searchStr) || 
                p.abbreviation.equalsIgnoreCase(searchStr) || 
                p.fullName.toUpperCase().equals(searchStr) || 
                p.name().equals(searchStr)) {
                return p;
            }
        }
        return null; // Không khớp cái nào thì trả về null
    }

    /**
     * In ra danh sách hướng dẫn nhập vị trí cho người dùng dễ nhìn thấy
     * ko hardcode vì có tận 3 funtion dùng
     */
    public static String getMenuDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append("Valid positions:\n");
        for (Position p : Position.values()) {
            sb.append(p.numberStr).append(". ")
              .append(p.fullName)
              .append(" (").append(p.abbreviation).append(")\n");
        }
        sb.append("You can enter Number, Abbreviation, or Full Name.");
        return sb.toString();
    }
}