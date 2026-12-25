# Smart Home Hub - Điều khiển nhà thông minh bằng lệnh văn bản/giọng nói qua mạng

Đồ án cuối kỳ môn **Lập trình mạng máy tính** - Khoa Công nghệ thông tin, HUTECH.

**Nhóm 09** | Ngôn ngữ: Java | IDE: Apache NetBeans (project Ant)

## 1. Thành viên nhóm

| STT | Họ và tên | MSSV | Phụ trách |
| --- | --- | --- | --- |
| 1 | Võ Ngọc Đức Mạnh | 2380601321 | [điền phần phụ trách] |
| 2 | [Họ tên] | [MSSV] | [điền phần phụ trách] |
| 3 | [Họ tên] | [MSSV] | [điền phần phụ trách] |
| 4 | [Họ tên] | [MSSV] | [điền phần phụ trách] |

Lớp: 23DTHE5 | Giảng viên: [Tên giảng viên]

## 2. Giới thiệu

Ứng dụng cho phép người dùng điều khiển các thiết bị trong nhà (đèn, quạt, điều hòa) bằng câu lệnh văn bản, ví dụ **"Bật đèn phòng khách"**. Câu lệnh được gửi qua mạng đến **Hub Server**, Hub phân tích lệnh rồi chuyển lệnh điều khiển đến đúng thiết bị và báo kết quả lại cho người dùng.

Trọng tâm của đề tài là **độ ổn định của luồng truyền tin** giữa các chương trình: gửi đúng gói tin, hiểu đúng lệnh, xử lý nhiều thiết bị/người dùng cùng lúc và cập nhật trạng thái tức thì. Chức năng nhập lệnh bằng giọng nói chỉ là phần hỗ trợ nhập liệu cho Client.

## 3. Kiến trúc hệ thống

Hệ thống gồm 3 chương trình độc lập, giao tiếp qua **TCP** bằng bản tin **JSON** (mỗi bản tin một dòng):

```
 Client (người dùng)  <--TCP/JSON-->  Hub Server  <--TCP/JSON-->  Thiết bị giả lập
```

| Thành phần | Vai trò |
| --- | --- |
| **Hub Server** | Nhận kết nối đa luồng, xác thực, phân tích lệnh, định tuyến lệnh đến thiết bị, theo dõi online/offline bằng Heartbeat, phát lại trạng thái cho mọi Client |
| **Client** | Giao diện Swing để nhập lệnh văn bản/giọng nói, hiển thị phản hồi và danh sách thiết bị theo phòng |
| **Thiết bị giả lập** | Cửa sổ mô phỏng đèn, quạt, điều hòa; nhận lệnh, đổi trạng thái, trả ACK; có nút giả lập mất mạng |

### Luồng xử lý một lệnh

1. Client gửi `CMD` (có mã yêu cầu) kèm câu lệnh.
2. Hub phân tích câu lệnh thành: hành động, loại thiết bị, vị trí.
3. Hub gửi `SET` xuống đúng thiết bị.
4. Thiết bị đổi trạng thái và trả `ACK` kèm đúng mã yêu cầu.
5. Hub trả kết quả cho Client và phát `UPDATE` cho các Client khác.
6. Quá thời gian chờ mà không có ACK thì Hub trả lỗi `TIMEOUT`.

### Các loại bản tin

`REGISTER`, `LOGIN`, `CMD`, `SET`, `ACK`, `ERROR`, `UPDATE`, `STATE_SYNC`, `PING`, `PONG`

Ví dụ một bản tin lệnh:

```json
{"id":"3d35a0d7","type":"CMD","sender":"client1","target":"HUB","payload":{"text":"Bật đèn phòng khách"},"timestamp":1797760300909}
```

## 4. Cấu trúc mã nguồn

```
DACK_NHOM09/
├── lib/                 Thư viện ngoài (gson-2.10.1.jar)
├── nbproject/           Cấu hình project NetBeans (Ant)
└── src/
    ├── common/          Dùng chung: Message, DeviceInfo, ProtocolConstants,
    │                    ErrorCode, Config, JsonHelper
    ├── server/          Hub Server
    │   ├── network/     Nhận kết nối, xử lý từng kết nối, Heartbeat
    │   ├── logic/       Phân tích lệnh, quản lý thiết bị, định tuyến
    │   └── ui/          Cửa sổ giám sát log
    ├── client/          Ứng dụng điều khiển
    │   ├── network/     Kết nối tới Hub
    │   ├── voice/       Nhập lệnh bằng giọng nói
    │   └── ui/          Giao diện Swing
    └── device/          Thiết bị giả lập
        ├── network/     Kết nối, đăng ký, trả ACK/PONG
        ├── model/       Trạng thái thiết bị
        └── ui/          Giao diện mô phỏng
```

## 5. Công nghệ

- Java SE (Socket TCP, đa luồng)
- Java Swing (giao diện)
- Gson 2.10.1 (xử lý JSON)
- Apache NetBeans, build bằng Ant

## 6. Hướng dẫn chạy

### Yêu cầu

- JDK 11 trở lên
- Apache NetBeans

### Mở project

1. Clone repository:
   ```
   git clone https://github.com/MAmbrose25/DACK_NHOM09.git
   ```
2. Trong NetBeans: **File → Open Project**, chọn thư mục `DACK_NHOM09`.
3. Kiểm tra mục **Libraries** có `lib/gson-2.10.1.jar`. Nếu thiếu: chuột phải **Libraries → Add JAR/Folder**, chọn file trong thư mục `lib`.
4. Đặt bảng mã UTF-8: **Properties → Sources → Encoding: UTF-8**.
5. Để log tiếng Việt hiển thị đúng: **Properties → Run → VM Options**:
   ```
   -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8
   ```

### Chạy thử

Mỗi chương trình có hàm `main` riêng, chạy bằng chuột phải vào file → **Run File** (Shift+F6). Thứ tự khởi động:

1. Hub Server (cổng mặc định **9090**, có thể đổi trong `common/Config.java`)
2. Một hoặc nhiều Thiết bị giả lập
3. Client điều khiển

Khi chạy trên nhiều máy trong cùng mạng LAN, nhập địa chỉ IP của máy chạy Hub vào Client và Thiết bị (không dùng `localhost`), đồng thời cho phép cổng 9090 qua tường lửa Windows.

### Lệnh mẫu

- `Bật đèn phòng khách`
- `Tắt quạt phòng ngủ`
- `Đặt điều hòa phòng ngủ 25 độ`

## 7. Tiến độ

- [x] Package `common`: bản tin JSON, hằng số giao thức, mã lỗi, cấu hình
- [ ] Bộ phân tích lệnh (`CommandParser`)
- [ ] Hub Server: nhận kết nối, đăng ký, định tuyến lệnh
- [ ] Mã yêu cầu, ACK, timeout
- [ ] Heartbeat và phát hiện thiết bị offline
- [ ] Thiết bị giả lập
- [ ] Client giao diện Swing
- [ ] Xác thực đơn giản (đăng nhập, mã bí mật thiết bị)
- [ ] Nhập lệnh bằng giọng nói
- [ ] Kiểm thử và demo

## 8. Quy ước làm việc nhóm

- Trước khi code: **Pull** để lấy bản mới nhất.
- Sau mỗi phần nhỏ chạy được: **Commit** với thông điệp rõ ràng rồi **Push**.
- Chỉ sửa package `common` khi cả nhóm đã thống nhất.
- Mỗi class có khối comment `@author` ghi họ tên, MSSV, lớp của người viết.
