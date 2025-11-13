import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class FindKeyword {
    static final String LOG_FOLDER = "logs";       // thư mục chứa log
    static final String OUTPUT_FILE = "ketqua.txt"; // file kết quả
    static final String KEYWORD = "login by 99";    // từ khóa cần tìm

    // Hàm tìm từ khóa trong 1 file
    public static List<String> searchInFile(File file) {
        List<String> results = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (line.contains(KEYWORD)) {
                    results.add(file.getName() + " - dòng " + lineNumber + " - " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Lỗi đọc file " + file.getName() + ": " + e.getMessage());
        }
        return results;
    }

    public static void main(String[] args) throws Exception {
        File folder = new File(LOG_FOLDER);
        if (!folder.exists()) {
            System.out.println("⚠️ Thư mục logs chưa tồn tại. Hãy chạy GenerateLogs.java trước!");
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));
        if (files == null || files.length == 0) {
            System.out.println("Không có file log nào trong thư mục.");
            return;
        }

        List<String> allResults = Collections.synchronizedList(new ArrayList<>());

        // Dùng 8 luồng để đọc song song 8 file một lúc
        ExecutorService executor = Executors.newFixedThreadPool(8);
        for (File file : files) {
            executor.submit(() -> {
                List<String> found = searchInFile(file);
                allResults.addAll(found);
            });
        }

        // Chờ tất cả luồng kết thúc
        executor.shutdown();
        executor.awaitTermination(15, TimeUnit.MINUTES);

        // Ghi kết quả ra file ketqua.txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE))) {
            writer.write("===== Kết quả tìm kiếm =====\n\n");
            for (String result : allResults) {
                writer.write(result + "\n");
            }
        }

        System.out.println("✅ Đã ghi kết quả tìm kiếm vào file " + OUTPUT_FILE);
    }
}
