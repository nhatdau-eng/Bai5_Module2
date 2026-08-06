package Circle;

public class TestCircle {
    public static void main(String[] args) {
        // Tạo đối tượng Circle đầu tiên bằng hàm tạo không tham số
        Circle c1 = new Circle();
        System.out.println("--- Đối tượng c1 (Mặc định) ---");
        System.out.println("Bán kính: " + c1.getRadius());
        System.out.println("Diện tích: " + c1.getArea());

        // Tạo đối tượng Circle thứ hai bằng hàm tạo có tham số
        Circle c2 = new Circle(3.5);
        System.out.println("\n--- Đối tượng c2 (Truyền tham số r = 3.5) ---");
        System.out.println("Bán kính: " + c2.getRadius());
        System.out.println("Diện tích: " + c2.getArea());
    }
}