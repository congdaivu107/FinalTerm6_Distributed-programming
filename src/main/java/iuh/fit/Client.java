import service.BookService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {

        Registry registry = LocateRegistry.getRegistry("localhost",8080);

        BookService bookService = (BookService) registry.lookup("bookService");

//        bookService.listRatedBooks("Charles E. Leiserson",3).forEach(System.out::println);

        try (Scanner sc = new Scanner(System.in)){
            while (true){
                System.out.println("==================================================================");
                System.out.println("1. Liệt kê danh sách các cuốn sách theo tác giả và trên bao nhiêu ");
                System.out.println("2. Thống kê số cuốn sách được dịch sang ngôn ngữ khác của từng tác giả");
                System.out.println("3. Cập nhật thêm một lượt đánh giá cho một cuốn sách");
                System.out.println("==================================================================");
                System.out.print("Chọn lựa chọn: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice ){
                    case 1 -> {
                        System.out.println("Nhập tên tác giả:");
                        String author = sc.nextLine();
                        System.out.println("Nhập rating: ");
                        int rating = Integer.parseInt(sc.nextLine());
                        bookService.listRatedBooks(author, rating).forEach(System.out::println);
                    }
                    case 2 -> {
                        bookService.countBooksByAuthor().forEach((k,v) -> System.out.println(k +":"+v));

                    }
                    case 3 -> {
                        System.out.println("Nhập mã sách:");
                        String isbn = sc.nextLine();
                        System.out.println("Nhập mã người đọc:");
                        String readerID = sc.nextLine();
                        System.out.println("Nhập comment:");
                        String comment = sc.nextLine();
                        System.out.println("Nhập đánh giá 1-5::");
                        int rating = Integer.parseInt(sc.nextLine());

                        System.out.println(bookService.updateReviews(isbn,readerID,rating,comment));
                    }
                    case 4 -> System.exit (0);
                }
            }
        }
    }
}
