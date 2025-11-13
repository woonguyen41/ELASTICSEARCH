import java.io.*;
import java.util.*;

public class GenerateLogs {
    public static void main(String[] args) {
        String folderName = "logs";
        File folder = new File(folderName);
        if (!folder.exists()) folder.mkdir();

        Random random = new Random();

        for (int i = 1; i <= 3000; i++) {
            String fileName = String.format("log_%04d_11_25.txt", i);
            File file = new File(folder, fileName);

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (int j = 1; j <= 20000; j++) {
                    if (random.nextDouble() < 0.0005) {
                        writer.write("[" + j + "] User login by 99 at 10:" + (10 + random.nextInt(50)) + ":00\n");
                    } else {
                        writer.write("[" + j + "] Server running task " + random.nextInt(1000) + "\n");
                    }
                }
            } catch (IOException e) {
                System.out.println("Lỗi ghi file: " + e.getMessage());
            }
        }

        System.out.println("✅ Đã tạo xong 3000 file log trong thư mục 'logs'");
    }
}
