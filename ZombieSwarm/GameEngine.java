package ZombieSwarm;
class Zombie {
    public static final int MAX_HEALTH = 100; 
    public int health = 100;
    public int positionX;
    public int positionY;
    private static final  byte[] textureData = new byte[1024 * 1024]; 

    public Zombie(int x, int y) {
        this.health = MAX_HEALTH;
       this.positionX = x;
        this.positionY = y;
    }

    public void takeDamage(int damage) {
        health -= damage;
    }
}

public class GameEngine {
    public static void main(String[] args) {
        System.out.println("--- KIỂM TRA LỖI TRẠNG THÁI ---");
        Zombie z1 = new Zombie(10, 20);
        Zombie z2 = new Zombie(50, 60);
        
        System.out.println("Máu z1 ban đầu: " + z1.health); // Lưu ý cảnh báo của IDE khi gọi z1.health
        System.out.println("Máu z2 ban đầu: " + z2.health);
        
        System.out.println("Người chơi bắn z1 mất 30 máu...");
        z1.takeDamage(30);
        
        System.out.println("Máu z1 hiện tại: " + z1.health);
        System.out.println("Máu z2 hiện tại (LỖI): " + z2.health); // z2 tự nhiên mất máu!

        System.out.println("\n--- KIỂM TRA BỘ NHỚ (CHUẨN BỊ CRASH) ---");
        Zombie[] swarm = new Zombie[10000];
        for (int i = 0; i < 10000; i++) {
            swarm[i] = new Zombie(i, i);
            if (i % 1000 == 0) {
                System.out.println("Đã sinh ra " + i + " zombie...");
            }
        }
    }
}