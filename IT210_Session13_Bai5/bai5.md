# Phần 1 - Kịch bản lỗi LazyInitializationException

## 1. Kịch bản xảy ra lỗi

* Entity `Prescription` có quan hệ với `PrescriptionDetails` để **LAZY**
* Service lấy danh sách đơn thuốc và trả về Controller
* Transaction kết thúc → **Session bị đóng**
* View (Thymeleaf) truy cập `prescription.details`
  → Hibernate không thể load dữ liệu
  → Ném lỗi: **LazyInitializationException**

---

## 2. Nguyên nhân

* Dữ liệu LAZY chưa được load khi còn Session
* Truy cập dữ liệu sau khi Session đã đóng

---

## 3. Cách khắc phục

### Cách 1: JOIN FETCH (khuyến nghị)

```java
SELECT p FROM Prescription p JOIN FETCH p.details
```

### Cách 2: DTO

* Lấy dữ liệu trong Service khi Session còn mở
* Map sang DTO rồi trả về View

### Cách 3: Open Session in View (OSIV)

* Giữ Session mở đến khi render View
* Không nên lạm dụng

### Cách 4: EAGER

```java
@OneToMany(fetch = FetchType.EAGER)
```

* Dễ gây chậm hệ thống → không khuyến khích

---

## 4. Kết luận

Lỗi xảy ra do truy cập dữ liệu LAZY ngoài Session.
Nên dùng **JOIN FETCH hoặc DTO** để xử lý.
