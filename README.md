# Bài tập 4 - Truy vấn HQL tìm thuốc hết hạn

## Phần 1 - Phân tích

Native Query viết trực tiếp theo bảng và cột trong database, ví dụ `SELECT * FROM medicines WHERE expiry_date < ?`. Cách này phụ thuộc mạnh vào tên bảng, tên cột và cú pháp SQL của database.

HQL viết theo entity và thuộc tính Java, ví dụ `from Medicine m where m.expiryDate < :currentDate`. Hibernate sẽ dịch HQL thành SQL phù hợp với dialect hiện tại.

HQL giúp mã nguồn an toàn hơn khi cấu hình database thay đổi vì code nghiệp vụ không phụ thuộc trực tiếp vào tên bảng hoặc tên cột vật lý. Nếu đổi tên cột bằng annotation `@Column(name = "...")`, repository vẫn dùng property `expiryDate`. HQL cũng hỗ trợ bind tham số bằng `:paramName`, tránh nối chuỗi thủ công và giảm nguy cơ SQL Injection.

## Phần 2 - Thực thi

Repository chính: `src/main/java/com/re/ss13/bt4/repository/MedicineRepository.java`

Truy vấn HQL:

```java
session.createQuery(
        "from Medicine m where m.expiryDate < :currentDate",
        Medicine.class)
    .setParameter("currentDate", currentDate)
    .getResultList();
```

Ở đây `Medicine` là tên entity, `expiryDate` là tên field Java, không phải tên bảng `medicines` hay cột `expiry_date`.
