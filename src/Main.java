import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);

        String msg = """
                \n--- Chương trình quản lý sách ---
                1. Thêm 1 cuốn sách
                2. Xóa 1 cuốn sách
                3. Thay đổi sách
                4. Xuất thông tin
                5. Tìm sách Lập trình
                6. Lấy sách tối đa theo giá
                7. Tìm kiếm theo tác giả
                0. Thoát
                Chọn chức năng: """;

        int chon = 0;
        do {
            System.out.print(msg);
            chon = Integer.parseInt(x.nextLine()); // Sử dụng parse để tránh trôi lệnh

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                }
                case 2 -> {
                    System.out.print("Nhập vào mã sách cần xóa: ");
                    int bookId = Integer.parseInt(x.nextLine());
                    try {
                        Book find = listBook.stream()
                                .filter(p -> p.getId() == bookId)
                                .findFirst()
                                .orElseThrow();
                        listBook.remove(find);
                        System.out.println("Đã xóa sách thành công!");
                    } catch (NoSuchElementException e) {
                        System.out.println("Không tìm thấy mã sách này.");
                    }
                }
                case 3 -> {
                    System.out.print("Nhập vào mã sách cần điều chỉnh: ");
                    int bookId = Integer.parseInt(x.nextLine());
                    listBook.stream()
                            .filter(p -> p.getId() == bookId)
                            .findFirst()
                            .ifPresentOrElse(
                                    p -> { p.input(); System.out.println("Cập nhật thành công!"); },
                                    () -> System.out.println("Không tìm thấy mã sách.")
                            );
                }
                case 4 -> {
                    System.out.println("\n--- Xuất thông tin danh sách ---");
                    listBook.forEach(p -> p.output());
                }
                case 5 -> {
                    System.out.println("\n--- Sách có tựa đề chứa 'Lập trình' ---");
                    listBook.stream()
                            .filter(p -> p.getTitle().toLowerCase().contains("lập trình"))
                            .forEach(Book::output);
                }
                case 6 -> {
                    System.out.print("Nhập số lượng tối đa K: ");
                    int K = Integer.parseInt(x.nextLine());
                    System.out.print("Nhập giá tối đa P: ");
                    double P = Double.parseDouble(x.nextLine());

                    listBook.stream()
                            .filter(p -> p.getPrice() <= P)
                            .limit(K)
                            .forEach(Book::output);
                }
                case 7 -> {
                    System.out.print("Nhập danh sách tác giả (cách nhau bởi dấu phẩy): ");
                    String input = x.nextLine();
                    List<String> authors = Arrays.asList(input.split("\\s*,\\s*"));

                    listBook.stream()
                            .filter(p -> authors.contains(p.getAuthor()))
                            .forEach(Book::output);
                }
                case 0 -> System.out.println("Tạm biệt!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }
}