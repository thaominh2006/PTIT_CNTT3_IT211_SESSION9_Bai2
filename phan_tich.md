# Phân tích cấp độ Log Levels đúng cho nghiệp vụ Flash Sale

## 3 trường hợp log và cấp độ phù hợp:

| Tình huống | Cấp độ log đúng | Lý do |
|------------|----------------|-------|
| Áp dụng thành công mã giảm giá | **INFO** | Đây là luồng xử lý bình thường, thành công, không có bất thường. INFO dùng để ghi nhận hành vi hệ thống, phục vụ kiểm soát nghiệp vụ và audit. |
| Mã giảm giá đã hết hạn (người dùng nhập sai) | **WARN** | Đây là lỗi do người dùng (invalid input) nhưng không ảnh hưởng đến hệ thống. WARN giúp sếp biết rằng "có vấn đề về mặt nghiệp vụ" nhưng **không cần can thiệp hệ thống**, chỉ cần cải thiện UX hoặc thống kê. |
| Lỗi mất kết nối Database khi kiểm tra mã | **ERROR** | Đây là lỗi hệ thống nghiêm trọng, cần xử lý ngay. ERROR cho biết một chức năng bị hỏng hoàn toàn do tầng hạ tầng (DB, network, memory...). Sếp phải nhìn vào ERROR log để biết chỗ nào cần sửa gấp. |

## Lợi ích khi phân loại đúng:
- **Lọc nhanh trong Production:** `grep ERROR application.log` sẽ chỉ ra lỗi hệ thống cần xử lý ngay.
- **Giảm nhiễu thông tin:** WARN không báo động sai, INFO giúp trace luồng thành công.
- **Tích hợp giám sát:** Dễ dàng cấu hình alert khi ERROR log tăng đột biến.