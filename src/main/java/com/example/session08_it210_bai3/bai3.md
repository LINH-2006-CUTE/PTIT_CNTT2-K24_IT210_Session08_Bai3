Phần 1 - Báo cáo phân tích (I/O) và Thiết kế giải pháp:
Xác định Input/Output:

- Input: Số tiền rút (withdrawAmount) kiểu dữ liệu Long 

- Output: Trả về lỗi "Số tiền phải >= 50000 và là bội số của 10.000" /  thông báo rút tiền thành công
* phương án sử dụng Custom Annotation:
dùng Annotation trong bài để kiểm tra 
* Pseudocode:
- dùng @NotNull để xử lý value == null -> true
- số tiền <50000 và chia cho 10000 mà dư -> false 
- Nhập số tiền đúng yêu cầu -> true