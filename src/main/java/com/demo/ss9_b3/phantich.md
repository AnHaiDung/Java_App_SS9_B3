1. 
- Công cụ cần dùng: Cookie.
- Tại sao không dùng Session: Session Lưu trữ tại Server và phụ thuộc vào phiên làm việc (Session ID lưu trong Cookie tạm thời). Khi trình duyệt đóng, phiên làm việc kết thúc và Session bị xóa. Nó không đáp ứng yêu cầu nhớ thiết lập sau khi tắt máy.

2. Để chống lại việc Hacker sử dụng JavaScript để đánh cắp Cookie, chúng ta sử dụng cờ HttpOnly. Khi một Cookie được gắn cờ HttpOnly, trình duyệt sẽ ngăn chặn mọi quyền truy cập từ các đoạn mã JavaScript