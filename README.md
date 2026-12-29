# Java_BTL | Quản lý hồ sơ bệnh nhân

Mở thư mục chứa `pom.xml` trong Apache NetBeans. Dự án dùng Maven, JDK 17 và Java Swing. Chọn **Clean and Build** rồi **Run Project**.

## Phân công

| Thành viên | Nhánh | Hai màn hình |
| --- | --- | --- |
| TV1 | `tv1-benh-nhan-bao-hiem` | Bệnh nhân và Bảo hiểm |
| TV2 | `tv2-bac-si-khoa` | Bác sĩ và Khoa |
| TV3 | `tv3-lich-hen-phieu-kham` | Lịch hẹn và Phiếu khám |
| TV4 | `tv4-benh-an-xet-nghiem` | Bệnh án và Xét nghiệm |
| TV5 | `tv5-thuoc-don-thuoc` | Thuốc và Đơn thuốc |

Mỗi người làm giao diện, DAO và Model cho phần của mình. Khi sửa bằng GUI Builder, kiểm tra cả hai file `.java` và `.form` trước khi commit. Thống nhất với nhóm trước khi sửa file chung như `MainFrame`, `UITheme` và `pom.xml`.

## Làm việc trong NetBeans

1. Lần đầu lấy dự án, chọn **Team → Git → Clone**. Chọn nhánh được phân công ở mục **Checkout Branch**. Nếu đã có bản Git, kiểm tra tên nhánh trước khi sửa.
2. Chọn **Git → Remote → Pull from Upstream** để cập nhật nhánh của mình. Để nhận phần đã ghép trên `main`, lưu công việc, Fetch rồi Merge Revision từ `origin/main` vào nhánh cá nhân.
3. Chọn **Git → Commit**, kiểm tra từng tệp rồi **Git → Remote → Push to Upstream**. Nếu chưa có upstream, chọn **Push** và đặt nhánh đích trùng tên nhánh cá nhân.
4. Tạo pull request trên GitHub từ nhánh cá nhân vào `main` để nhóm kiểm tra trước khi ghép.

## Cấu hình riêng trên mỗi máy

Mỗi thành viên tự cấu hình SQL Server và tự tạo `QL_HSBN_DB/DBConnection.java` trong Source Packages khi cần. Giữ toàn bộ kết nối, file SQL, bản sao lưu và dữ liệu bệnh nhân trên máy cá nhân. Không ghi mật khẩu vào DAO, Model, file giao diện hoặc tài liệu.

Git bỏ qua package DB và các file riêng theo `.gitignore`. Kiểm tra danh sách thay đổi trước mỗi commit. Nếu thấy tệp riêng trong danh sách, dừng commit và báo trưởng nhóm.
