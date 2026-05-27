Phần 1 – Phân tích lỗi trong khai báo của Junior dev

Đoạn code:

@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId,
@RequestBody Product p) {
...
}

Có ít nhất 2 lỗi chính:

Lỗi 1: Dùng @PostMapping thay vì @PutMapping

POST thường dùng để tạo mới tài nguyên.

Trong yêu cầu nghiệp vụ:

PUT /api/v1/products/{productId}

đây là thao tác cập nhật toàn bộ dữ liệu sản phẩm, nên phải dùng:

@PutMapping("/products/{productId}")

Giải thích:

POST → Create
PUT → Update toàn bộ
PATCH → Update một phần
DELETE → Xóa
Lỗi 2: productId để kiểu String không phù hợp

Thông thường ID sản phẩm là số (Long, Integer).

Ví dụ:

@PutMapping("/products/{productId}")
public Product updateProduct(
@PathVariable Long productId,
@RequestBody Product p)

Nếu dùng String:

Không sai cú pháp hoàn toàn
Nhưng dễ gây lỗi logic
Không nhất quán với kiểu dữ liệu ID trong Product

Ví dụ:

/api/v1/products/abc

Nếu ID phải là số thì "abc" không hợp lệ.

Ngoài ra còn một điểm thiếu:

Junior dev chưa xử lý trường hợp:

productId không tồn tại

Theo yêu cầu cần trả lỗi phù hợp:

404 Not Found