# Phần 1 - Phân tích logic Derived Query

## Bối cảnh

Hệ thống cần lọc sản phẩm theo:

- `category`: danh mục sản phẩm người dùng chọn.
- `maxPrice`: mức giá tối đa người dùng nhập.
- `stockQuantity > 0`: sản phẩm bắt buộc còn hàng.

Code hiện tại:

```java
List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);
```

## Điểm sai sót 1: Không lọc sản phẩm còn hàng

Tên phương thức hiện tại chỉ tạo điều kiện theo `category` và `price < maxPrice`.

Điều kiện nghiệp vụ yêu cầu sản phẩm phải còn hàng, tức là:

```text
stockQuantity > 0
```

Nhưng phương thức hiện tại không có phần điều kiện liên quan đến `stockQuantity`, nên các sản phẩm đã hết hàng vẫn có thể xuất hiện trong kết quả.

## Điểm sai sót 2: Dùng `LessThan` làm mất sản phẩm có giá đúng bằng mức tối đa

Quy tắc nghiệp vụ yêu cầu trả về sản phẩm có giá nhỏ hơn hoặc bằng mức giá khách hàng nhập:

```text
price <= maxPrice
```

Nhưng phương thức hiện tại dùng:

```java
PriceLessThan
```

Điều này tương đương:

```text
price < maxPrice
```

Vì vậy, sản phẩm có giá đúng bằng `maxPrice` sẽ bị loại khỏi danh sách kết quả.

## Test case minh họa

Giả sử người dùng lọc:

```text
category = "Điện thoại"
maxPrice = 10_000_000
```

Dữ liệu mẫu:

| ID | Tên sản phẩm | Category | Price | Stock Quantity | Kỳ vọng |
|---:|---|---|---:|---:|---|
| 1 | iPhone A | Điện thoại | 9.500.000 | 3 | Xuất hiện |
| 2 | Samsung B | Điện thoại | 10.000.000 | 5 | Xuất hiện |
| 3 | Xiaomi C | Điện thoại | 8.000.000 | 0 | Không xuất hiện |
| 4 | Laptop D | Laptop | 9.000.000 | 4 | Không xuất hiện |

Với phương thức hiện tại:

```java
findByCategoryAndPriceLessThan("Điện thoại", 10_000_000D)
```

Kết quả có thể là:

| ID | Tên sản phẩm | Lý do |
|---:|---|---|
| 1 | iPhone A | Đúng category, giá nhỏ hơn 10.000.000 |
| 3 | Xiaomi C | Đúng category, giá nhỏ hơn 10.000.000 nhưng đã hết hàng |

Sản phẩm `Samsung B` không xuất hiện vì giá đúng bằng `10.000.000`, trong khi nghiệp vụ yêu cầu vẫn phải hiển thị.

## Kết luận

Phương thức Derived Query đúng nên là:

```java
List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
        String category,
        Double maxPrice,
        Integer stockQuantity
);
```

Khi gọi phương thức, truyền `stockQuantity = 0` để biểu diễn điều kiện `stockQuantity > 0`:

```java
productRepository.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
        category,
        maxPrice,
        0
);
```
