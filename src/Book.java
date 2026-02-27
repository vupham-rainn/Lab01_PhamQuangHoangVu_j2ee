import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;

    // 1. Constructor không tham số (Chuẩn)
    public Book() {
    }

    // 2. Constructor đầy đủ tham số
    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // 3. Các Getter và Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // 4. Ghi đè phương thức toString để hiển thị thông tin sách nhanh
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                '}';
    }
    public void input() {
        Scanner x = new Scanner(System.in);
        System.out.print("Nhập mã sách: ");
        this.id = Integer.parseInt(x.nextLine());

        System.out.print("Nhập tên sách: ");
        this.title = x.nextLine();

        System.out.print("Nhập Tác giả: ");
        this.author = x.nextLine();

        System.out.print("Nhập Đơn giá: ");
        // Lưu ý: Dùng nextDouble() hoặc parseDouble() tùy theo kiểu dữ liệu double đã chọn
        this.price = Double.parseDouble(x.nextLine());
    }

    public void output() {
        String msg = """
            BOOK: id= %d, title=%s, author=%s, price=%.2f
            """.formatted(id, title, author, price);
        System.out.println(msg);
    }


}