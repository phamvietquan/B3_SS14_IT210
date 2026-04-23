# Phân tích bài toán Flash Sale (Concurrency & Isolation Level)

## 1. Input / Output

- **Input:**
    - productId
    - quantity

- **Output:**
    - Thành công: Tạo đơn hàng + trừ kho
    - Thất bại: Thông báo "Hết hàng" hoặc "Hệ thống bận"

---

## 2. Vấn đề (Concurrency)

Trong Flash Sale, nhiều người dùng truy cập cùng lúc:

- Nhiều thread cùng đọc:
    - stock = 1

- Sau đó:
    - Cả 2 đều kiểm tra đủ hàng
    - Cùng thực hiện trừ kho

→ Kết quả:
- stock có thể âm hoặc bán vượt số lượng thực tế

=> Gây ra lỗi **Over-selling (bán lố)**

---

## 3. Nguyên nhân

- Không kiểm soát truy cập đồng thời (concurrency)
- Các transaction không được cô lập đúng mức
- Dữ liệu bị nhiều transaction ghi đè

---

## 4. Giải pháp

### ✔ Sử dụng Optimistic Locking (@Version)

- Thêm field version vào entity Product
- Mỗi lần update:
    - Hibernate kiểm tra version
    - Nếu bị thay đổi bởi transaction khác → báo lỗi

→ Ngăn chặn việc ghi đè dữ liệu

---

## 5. Quy trình xử lý

1. Begin Transaction
2. Lấy thông tin Product
3. Kiểm tra stock
    - Nếu không đủ → báo "Hết hàng"
4. Trừ stock
5. Tạo Order
6. Commit
7. Nếu lỗi → rollback

---

## 6. Xử lý ngoại lệ

- Nếu xảy ra lỗi concurrency:
    - Bắt exception (StaleObjectStateException)

- Thông báo:
    - "Hệ thống đang bận, vui lòng thử lại sau"

---

## 7. Kết luận

- Nguyên nhân chính: Concurrency → nhiều luồng truy cập cùng lúc
- Giải pháp: Sử dụng Optimistic Lock (@Version)
- Đảm bảo:
    - Không xảy ra bán lố
    - Dữ liệu luôn nhất quán