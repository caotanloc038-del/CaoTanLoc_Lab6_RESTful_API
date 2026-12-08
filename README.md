# LAB 6 – RESTful API & Retrofit

## Thông tin sinh viên

- Họ và tên: Cao Tấn Lộc
- MSSV: Điền mã số sinh viên
- Trường: Cao đẳng Văn Lang Sài Gòn
- Ngành: Công nghệ thông tin

## Mục tiêu

Xây dựng ứng dụng Android lấy danh sách sản phẩm từ FakeStoreAPI bằng Retrofit, sử dụng kiến trúc MVVM kết hợp Coroutines.

## Công nghệ sử dụng

- Kotlin
- Retrofit 2.11.0
- Gson
- OkHttp
- RecyclerView
- LiveData
- ViewModel
- Coroutines
- Coil
- ViewBinding

## Chức năng

- Lấy danh sách sản phẩm từ RESTful API.
- Hiển thị tên, giá và hình ảnh sản phẩm.
- Hiển thị ProgressBar trong quá trình tải dữ liệu.
- Xử lý lỗi kết nối mạng.
- Cho phép thử lại khi kết nối thất bại.

## Minh chứng thực hành
![comang.png](screenshots/comang.png)
![dangload.png](screenshots/dangload.png)
![khongcomang.png](screenshots/khongcomang.png)

![logcat.png](screenshots/logcat.png)
![chitietsanpham.png](screenshots/chitietsanpham.png)
## Kết luận

Qua bài thực hành, em hiểu được cách kết nối ứng dụng Android với RESTful API, chuyển đổi dữ liệu JSON sang đối tượng Kotlin và sử dụng kiến trúc MVVM kết hợp Coroutines để quản lý dữ liệu, xử lý trạng thái giao diện.