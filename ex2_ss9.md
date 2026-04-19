Phan 1:

Khi một khách mới truy cập lần đầu, cookie guest_name chưa tồn tại.

Spring Boot mặc định coi @CookieValue(\"guest_name\") là bắt buộc. Nếu cookie không có, nó sẽ ném ngay MissingRequestCookieException và trả về 400 Bad Request.

Vì exception xảy ra trước khi hàm được gọi, nên đoạn if (guestName == null) không bao giờ chạy tới. Đó là lý do check này vô dụng.
