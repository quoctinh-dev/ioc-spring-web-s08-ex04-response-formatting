import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

/*
Bối cảnh: Thay vì trả về một mảng trắng hoặc một Object đơn lẻ, bạn cần bọc chúng vào một chuẩn chung để Frontend dễ xử lý.
Yêu cầu: Thiết kế một mẫu JSON trả về cho API "Lấy danh sách bác sĩ" bao gồm các phần:
status: Trạng thái (success/error).
code: HTTP Status code (200).
data: Mảng chứa danh sách bác sĩ.
meta: Thông tin phân trang (tổng số bản ghi, trang hiện tại).
Thực hành: Viết một class Java ApiResponse<T> để tự động tạo ra cấu trúc này.
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private String status;
    private Integer code;
    private T data;
    private Map<String,Integer> meta;
}