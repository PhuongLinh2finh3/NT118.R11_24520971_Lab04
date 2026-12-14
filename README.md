# LAB 04 – ANIMATION | ANDROID DEVELOPMENT

![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white) ![Java](https://img.shields.io/badge/Language-Java-orange) ![XML](https://img.shields.io/badge/Layout-XML-blue) ![Gradle](https://img.shields.io/badge/Build-Gradle-02303A?logo=gradle)

## 1. Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Họ và tên | Trần Thị Phương Linh |
| MSSV | 24520971 |
| Môn học | Phát triển ứng dụng trên thiết bị di động (NT118.R12) |
| Giảng viên hướng dẫn | TS. Phan Xuân Thiện |
| Trường | Trường Đại học Công nghệ Thông tin – ĐHQG TP.HCM |
| Khoa | Mạng máy tính và Truyền thông |
| Bài thực hành | Lab 04 – Animation |

## 2. Giới thiệu

Ứng dụng Android minh họa các hiệu ứng hoạt ảnh trên logo UIT bằng hai phương pháp: khai báo tài nguyên XML và khởi tạo trực tiếp bằng Java. Ngoài ra, ứng dụng hỗ trợ hai hiệu ứng chuyển cảnh giữa `MainActivity` và `NewActivity`.

### Mục tiêu

- Sử dụng AlphaAnimation, ScaleAnimation, RotateAnimation và TranslateAnimation.
- Kết hợp nhiều hiệu ứng bằng AnimationSet.
- So sánh cách triển khai animation bằng XML và Java.
- Xử lý sự kiện kết thúc animation bằng AnimationListener.
- Tạo hiệu ứng chuyển Activity bằng ActivityOptions.

## 3. Công nghệ và môi trường

| Thành phần | Công nghệ |
|---|---|
| IDE | Android Studio |
| Ngôn ngữ | Java |
| Giao diện | XML – Empty Views Activity |
| Build system | Gradle |
| Package | `com.example.lab04` |
| Thiết bị kiểm thử theo báo cáo | Xiaomi 23117RA68G – USB debugging |

## 4. Nội dung thực hành

### Bài 1 – Sử dụng Animation từ file XML

Các hiệu ứng được khai báo trong `app/src/main/res/anim/`, nạp bằng `AnimationUtils.loadAnimation()` và áp dụng lên ImageView `iv_uit_logo` khi người dùng nhấn nút ở cột **From XML**.

### Bài 2 – Sử dụng Animation từ code Java

Khởi tạo trực tiếp 10 hiệu ứng tương ứng trong `MainActivity.java` bằng các lớp animation của Android. Các nút ở cột **From CODE** cho phép đối chiếu kết quả với phương pháp XML.

### Danh sách 10 hiệu ứng

| STT | Hiệu ứng | File XML | Lớp Java | Mô tả |
|---|---|---|---|---|
| 1 | Fade In | `anim_fade_in.xml` | AlphaAnimation | Hiện dần, 0 → 1, 1000 ms |
| 2 | Fade Out | `anim_fade_out.xml` | AlphaAnimation | Mờ dần, 1 → 0, 1000 ms |
| 3 | Blink | `anim_blink.xml` | AlphaAnimation | Nhấp nháy, 300 ms, REVERSE, repeatCount = 3 |
| 4 | Zoom In | `anim_zoom_in.xml` | ScaleAnimation | Phóng to gấp 3, 1000 ms |
| 5 | Zoom Out | `anim_zoom_out.xml` | ScaleAnimation | Thu nhỏ còn 50%, 1000 ms |
| 6 | Rotate | `anim_rotate.xml` | RotateAnimation | Xoay 360°, 600 ms, repeatCount = 2 |
| 7 | Move | `anim_move.xml` | TranslateAnimation | Dịch phải 75% chiều rộng vùng chứa, 800 ms |
| 8 | Slide Up | `anim_slide_up.xml` | ScaleAnimation | Co chiều cao về 0 từ cạnh trên, 500 ms |
| 9 | Bounce | `anim_bounce.xml` | ScaleAnimation | Bung theo chiều dọc với BounceInterpolator, 500 ms |
| 10 | Combine | `anim_combine.xml` | AnimationSet | Phóng to (4000 ms) kết hợp xoay (500 ms, repeatCount = 2) |

Khi hiệu ứng kết thúc, ứng dụng hiển thị Toast `Animation Stopped`. Thuộc tính `fillAfter` được sử dụng để giữ trạng thái cuối của các hiệu ứng phù hợp; Blink và Rotate trở về trạng thái ban đầu.

### Bài 3 – Tạo Animation khi start Activity mới

Người dùng chọn chế độ chuyển cảnh rồi nhấn logo UIT để mở `NewActivity`. Tiêu đề màn hình được truyền qua Intent với khóa `mode_info`. Nút **BACK** gọi `finish()` để quay lại màn hình chính.

| Chế độ | Animation vào | Animation ra | Kết quả |
|---|---|---|---|
| 3a – Fade In/Out | `anim_fade_in.xml` | `anim_fade_out.xml` | Màn hình mới hiện dần, màn hình cũ mờ dần |
| 3b – Phải → Trái | `slide_in_right.xml` | `slide_out_left.xml` | Màn hình mới trượt vào từ phải, đẩy màn hình cũ sang trái |

Chế độ 3b là chế độ mặc định. Hai animation trượt có thời lượng 600 ms và sử dụng `accelerate_decelerate_interpolator`.

## 5. Cấu trúc dự án

Các thành phần chính theo báo cáo thực hành:

```text
NT118.R11_24520971_Lab04/
├── app/
│   └── src/main/
│       ├── java/com/example/lab04/
│       │   ├── MainActivity.java
│       │   └── NewActivity.java
│       ├── res/
│       │   ├── anim/                 # 10 hiệu ứng và 2 animation trượt
│       │   ├── drawable/             # Logo UIT
│       │   ├── layout/
│       │   │   ├── activity_main.xml
│       │   │   ├── activity_new.xml
│       │   │   └── layout_header_info.xml
│       │   └── values/
│       │       ├── dimens.xml
│       │       └── strings.xml
│       └── AndroidManifest.xml
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

## 6. Hướng dẫn cài đặt và chạy

### Bước 1: Clone repository

```bash
git clone https://github.com/PhuongLinh2finh3/NT118.R11_24520971_Lab04.git
cd NT118.R11_24520971_Lab04
```

### Bước 2: Mở project

1. Mở Android Studio và chọn **Open**.
2. Chọn thư mục vừa clone.
3. Chờ Gradle Sync hoàn tất và cài đặt Android SDK được yêu cầu nếu cần.

### Bước 3: Chạy ứng dụng

1. Khởi động Android Emulator hoặc kết nối điện thoại đã bật USB debugging.
2. Chọn thiết bị trên thanh công cụ Android Studio.
3. Chọn cấu hình `app` và nhấn **Run** (`Shift + F10`).

## 7. Hướng dẫn sử dụng và kết quả thực thi

| Chức năng | Thao tác | Kết quả theo báo cáo |
|---|---|---|
| Bài 1 | Nhấn một nút From XML | Logo UIT chạy hiệu ứng tương ứng |
| Bài 2 | Nhấn một nút From CODE | Logo chạy hiệu ứng tương đương nhóm XML |
| Bài 3a | Chọn 3a: Fade, nhấn logo | NewActivity xuất hiện bằng hiệu ứng Fade In/Out |
| Bài 3b | Chọn 3b: Phải → Trái, nhấn logo | NewActivity đẩy MainActivity sang trái |
| Quay lại | Nhấn BACK | Trở về MainActivity |

Giao diện chính gồm header thông tin sinh viên, vùng logo UIT, thanh chọn chế độ chuyển cảnh và hai cột nút hiệu ứng. NewActivity có nền hồng `#FF4081`, header dùng chung và nút BACK.

## 8. Tổng kết

Theo báo cáo thực hành, ứng dụng đã hoàn thành 10 hiệu ứng bằng XML, 10 hiệu ứng tương ứng bằng Java và hai chế độ chuyển Activity. Qua bài thực hành, sinh viên nắm được cách tổ chức tài nguyên animation, xử lý sự kiện và xây dựng hiệu ứng chuyển cảnh trong Android.

---

**Thực hiện bởi Trần Thị Phương Linh – 24520971 | UIT – 2026**
