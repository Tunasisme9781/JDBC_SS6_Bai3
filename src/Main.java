import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] danhSachBienSo = new String[0]; // Khởi tạo mảng ban đầu rỗng

        // Regex kiểm tra định dạng biển số xe dạng: 30F-123.45 hoặc 29AA-123.45
        // - ^\d{2}: 2 chữ số đầu (Mã tỉnh)
        // - [A-Z]{1,2}: 1 hoặc 2 chữ cái (Sê-ri đăng ký)
        // - -: dấu gạch ngang
        // - \d{3}\.\d{2}$: 3 chữ số, dấu chấm, 2 chữ số
        String bienSoRegex = "^\\d{2}[A-Z]{1,2}-\\d{3}\\.\\d{2}$";

        int choice;

        do {
            System.out.println("\n***************** QUẢN LÝ BIỂN SỐ XE *****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ ký tự xuống dòng thừa

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số xe muốn thêm: ");
                    int n = scanner.nextInt();
                    scanner.nextLine(); // Đọc bỏ ký tự xuống dòng

                    // Tạo một mảng mới có kích thước bằng mảng cũ + số lượng phần tử thêm mới
                    String[] mangMoi = new String[danhSachBienSo.length + n];

                    // Sao chép các phần tử từ mảng cũ sang mảng mới (nếu có)
                    System.arraycopy(danhSachBienSo, 0, mangMoi, 0, danhSachBienSo.length);

                    // Nhập các biển số mới
                    for (int i = danhSachBienSo.length; i < mangMoi.length; i++) {
                        while (true) {
                            System.out.print("Nhập biển số xe thứ " + (i + 1) + " (VD: 30F-123.45): ");
                            String bs = scanner.nextLine().trim().toUpperCase(); // Tự động viết hoa

                            if (Pattern.matches(bienSoRegex, bs)) {
                                mangMoi[i] = bs;
                                break;
                            } else {
                                System.out.println("Biển số không đúng định dạng (VD mẫu: 30F-123.45). Vui lòng nhập lại!");
                            }
                        }
                    }
                    danhSachBienSo = mangMoi; // Cập nhật lại mảng chính
                    System.out.println("=> Thêm danh sách biển số xe thành công!");
                    break;

                case 2:
                    if (danhSachBienSo.length == 0) {
                        System.out.println("Danh sách biển số xe đang trống!");
                    } else {
                        System.out.println("--- DANH SÁCH BIỂN SỐ XE ---");
                        for (int i = 0; i < danhSachBienSo.length; i++) {
                            System.out.println((i + 1) + ". " + danhSachBienSo[i]);
                        }
                    }
                    break;

                case 3:
                    if (danhSachBienSo.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.print("Nhập biển số xe chính xác cần tìm: ");
                        String tuKhoa = scanner.nextLine().trim().toUpperCase();
                        boolean timThay = false;

                        for (int i = 0; i < danhSachBienSo.length; i++) {
                            if (danhSachBienSo[i].equals(tuKhoa)) {
                                System.out.println("=> Tìm thấy biển số '" + tuKhoa + "' tại vị trí thứ " + (i + 1) + " trong danh sách.");
                                timThay = true;
                                break;
                            }
                        }
                        if (!timThay) {
                            System.out.println("=> Không tìm thấy biển số '" + tuKhoa + "' trong hệ thống.");
                        }
                    }
                    break;

                case 4:
                    if (danhSachBienSo.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.print("Nhập mã tỉnh cần tìm (2 chữ số đầu, VD: 29 hoặc 30): ");
                        String maTinh = scanner.nextLine().trim();

                        if (maTinh.length() != 2 || !Pattern.matches("^\\d{2}$", maTinh)) {
                            System.out.println("Mã tỉnh không hợp lệ (Phải là số có 2 chữ số)!");
                        } else {
                            System.out.println("--- Các biển số thuộc mã tỉnh " + maTinh + " ---");
                            boolean coBienSo = false;
                            for (String bs : danhSachBienSo) {
                                // Kiểm tra xem chuỗi biển số có bắt đầu bằng mã tỉnh hay không
                                if (bs.startsWith(maTinh)) {
                                    System.out.println("- " + bs);
                                    coBienSo = true;
                                }
                            }
                            if (!coBienSo) {
                                System.out.println("Không tìm thấy biển số nào thuộc tỉnh này.");
                            }
                        }
                    }
                    break;

                case 5:
                    if (danhSachBienSo.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        // Thuật toán sắp xếp nổi bọt (Bubble Sort) áp dụng cho String
                        for (int i = 0; i < danhSachBienSo.length - 1; i++) {
                            for (int j = 0; j < danhSachBienSo.length - i - 1; j++) {
                                // Sử dụng phương thức compareTo() để so sánh thứ tự chuỗi
                                if (danhSachBienSo[j].compareTo(danhSachBienSo[j + 1]) > 0) {
                                    String temp = danhSachBienSo[j];
                                    danhSachBienSo[j] = danhSachBienSo[j + 1];
                                    danhSachBienSo[j + 1] = temp;
                                }
                            }
                        }
                        System.out.println("=> Đã sắp xếp danh sách biển số tăng dần. Chọn chức năng 2 để xem kết quả.");
                    }
                    break;

                case 6:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 1 đến 6.");
            }
        } while (choice != 6);

        scanner.close();
    }
}