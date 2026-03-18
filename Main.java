import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();
        while (true) {
            System.out.println("1. Thêm mới sản phẩm ");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhập thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Loại (1: Physical, 2: Digital): ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    String id;
                    while (true){
                        System.out.print("ID: ");
                           id = sc.nextLine();
                        if(db.isExitId(id)){
                            System.out.println("ID đã tồn tại");
                        }else {
                            break;
                        }
                    }
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Giá: ");
                    double price = sc.nextDouble();
                    System.out.print(type == 1 ? "Weight: " : "Size (MB): ");
                    double extra = sc.nextDouble();
                    Product p = ProductFactory.createProduct(type, id, name, price, extra);
                    db.addProduct(p);
                    break;
                case 2:
                    db.displayAll();
                    break;
                case 3:
                    System.out.print("Nhập ID cần sửa: ");
                    String uid = sc.nextLine();
                    System.out.print("Tên mới: ");
                    String newName = sc.nextLine();
                    System.out.print("Giá mới: ");
                    double newPrice = sc.nextDouble();
                    System.out.print("Nhập Weight hoặc Size mới: ");
                    double newExtra = sc.nextDouble();
                    sc.nextLine();
                    db.updateProduct(uid, newName, newPrice,newExtra);
                    break;
                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    String did = sc.nextLine();
                    db.deleteProduct(did);
                    break;
                case 5:
                    System.out.println("Thoát...");
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}
