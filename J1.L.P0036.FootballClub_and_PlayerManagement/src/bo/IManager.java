/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package bo;
/**
 *
 * @author Minh
 */
import java.util.List;
// Sử dụng Generic <T> để tạo một "bản hợp đồng" chung cho mọi Manager.
public interface IManager<T> {
    // Các hàm Read cơ bản
    List<T> getAll();
    // Bộ hàm quản lý trạng thái đồng bộ dữ liệu (Dirty Flag Pattern)
    boolean isSaved();
    void setSaved(boolean status);
    // Hàm Create (Thêm mới) - Ném lỗi ra ngoài để Controller tự bắt và in thông báo
    boolean add(T x) throws Exception;
    // Hàm tìm kiếm gốc, trả về 1 đối tượng dựa trên ID
    T searchById(String id);
    // Ép Manager phải có hàm tự in ra bảng format chuẩn
    String getTable(List<T> list);
    // Các hàm FileIO - Bắt buộc đẩy TryCtach lên tầng giao diện xử lý
    void saveToFile() throws Exception;
    void readFromFile() throws Exception;
}