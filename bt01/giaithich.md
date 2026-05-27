Phần 1 – Phân tích logic

Lý do client nhận về:

[Movie@3a1b2c3d, Movie@4f2e1a0b]

thay vì JSON là do phương thức:

return movies.toString();

đang trả về chuỗi String, không phải danh sách đối tượng Movie.

Gốc rễ của vấn đề

movies là một List<Movie>. Khi gọi:

movies.toString()

Java sẽ gọi toString() của ArrayList.

ArrayList.toString() tiếp tục gọi toString() của từng phần tử (Movie).

Nhưng class Movie không override toString(), nên Java dùng phương thức mặc định của lớp Object:

TênClass@MãHash

Ví dụ:

Movie@3a1b2c3d
Movie@4f2e1a0b

nên kết quả cuối cùng là:

[Movie@3a1b2c3d, Movie@4f2e1a0b]

Đây chỉ là chuỗi mô tả object trong bộ nhớ, không phải JSON hợp lệ, nên frontend không thể parse.

Spring Boot có sẵn thư viện Jackson để tự động chuyển object Java → JSON. Nhưng điều này chỉ hoạt động khi trả về đối
tượng/List, không phải String.