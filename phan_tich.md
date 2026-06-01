# Phần 1 - Phân tích logic

## 1. Sự khác biệt giữa CSRF trong ứng dụng Web truyền thống và REST API

### CSRF trong ứng dụng Web truyền thống (Session-Based)

Trong ứng dụng web truyền thống, người dùng đăng nhập và máy chủ lưu trạng thái đăng nhập trong Session. Trình duyệt sẽ tự động gửi Cookie Session trong mỗi request tiếp theo.

Ví dụ:

1. Người dùng đăng nhập vào hệ thống.
2. Server tạo Session và gửi SessionID về Cookie.
3. Trình duyệt tự động đính kèm Cookie vào mọi request.

Điều này tạo ra nguy cơ tấn công CSRF (Cross-Site Request Forgery). Kẻ tấn công có thể lừa người dùng truy cập một trang độc hại và trình duyệt sẽ tự động gửi Cookie xác thực đến website hợp lệ, dẫn đến việc thực hiện các thao tác ngoài ý muốn.

Để ngăn chặn điều này, Spring Security sử dụng CSRF Token nhằm xác minh rằng request thực sự được gửi từ ứng dụng hợp lệ.

---

### CSRF trong REST API (Stateless / Token-Based)

Đối với REST API hiện đại, đặc biệt là Mobile App hoặc SPA (Single Page Application), hệ thống thường sử dụng JWT hoặc Access Token.

Quy trình hoạt động:

1. Người dùng đăng nhập.
2. Server trả về JWT Token.
3. Client lưu Token.
4. Mỗi request sẽ gửi Token trong Header Authorization.

Ví dụ:

```http
Authorization: Bearer eyJhbGciOiJIUzI1Ni...
```

Khác với Cookie, trình duyệt không tự động gửi JWT Token.

Do đó:

- Hacker không thể lợi dụng trình duyệt để tự động gửi JWT.
- Nguy cơ CSRF gần như không còn trong mô hình Token-Based.

Vì vậy nhiều REST API lựa chọn vô hiệu hóa CSRF để tránh các lỗi 403 không cần thiết.

---

## 2. Tại sao không nên vô hiệu hóa CSRF một cách mù quáng?

Việc tắt CSRF hoàn toàn trên một ứng dụng web truyền thống có thể gây ra lỗ hổng bảo mật nghiêm trọng.

Ví dụ:

1. Người dùng đăng nhập vào hệ thống ngân hàng.
2. Session được lưu trong Cookie.
3. Người dùng truy cập một website độc hại.
4. Website độc hại gửi request POST tới hệ thống ngân hàng.
5. Trình duyệt tự động gửi Cookie Session.
6. Server tưởng đây là request hợp lệ và thực hiện giao dịch.

Nếu CSRF Protection bị vô hiệu hóa:

- Thay đổi mật khẩu trái phép.
- Chuyển tiền trái phép.
- Xóa dữ liệu.
- Thực hiện các hành động nhạy cảm khác.

Do đó:

- Với ứng dụng Web sử dụng Session + Cookie → nên bật CSRF.
- Với REST API sử dụng JWT hoặc Token trong Header → có thể vô hiệu hóa CSRF hoặc cấu hình CSRF phù hợp với API.