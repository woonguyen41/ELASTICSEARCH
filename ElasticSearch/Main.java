import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.util.concurrent.*;

public class Main extends JFrame {
    private JButton btnGenerate, btnSearch;
    private JTextArea logArea;
    private JProgressBar progressBar;

    private final String FOLDER_NAME = "logs";
    private final int FILE_COUNT = 3000;
    private final int LINES_PER_FILE = 20000;
    private final String KEYWORD = "login by 99";

    public Main() {
        setTitle("Bài Tập Lớn - Thuật Giải Song Song");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("CHƯƠNG TRÌNH XỬ LÝ LOG SONG SONG", SwingConstants.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        title.setBounds(100, 10, 500, 30);
        add(title);

        btnGenerate = new JButton("Tạo 3000 File Log");
        btnGenerate.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnGenerate.setBounds(100, 60, 200, 40);
        add(btnGenerate);

        btnSearch = new JButton("Tìm 'login by 99'");
        btnSearch.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnSearch.setBounds(400, 60, 200, 40);
        add(btnSearch);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBounds(50, 120, 600, 280);
        add(scroll);

        progressBar = new JProgressBar();
        progressBar.setBounds(50, 420, 600, 25);
        progressBar.setStringPainted(true);
        add(progressBar);

        // Xử lý sự kiện nút
        btnGenerate.addActionListener(e -> new Thread(this::generateLogs).start());
        btnSearch.addActionListener(e -> new Thread(this::searchKeyword).start());
    }

    // ======= TẠO FILE LOG =======
    // ======= TẠO FILE LOG (PHIÊN BẢN ỔN ĐỊNH NHANH HƠN) =======
private void generateLogs() {
    disableButtons();
    logArea.append("🧾 Đang tạo 3000 file log...\n");

    try {
        File folder = new File(FOLDER_NAME);
        if (!folder.exists()) folder.mkdir();

        progressBar.setMaximum(FILE_COUNT);
        progressBar.setValue(0);

        for (int i = 1; i <= FILE_COUNT; i++) {
            String fileName = String.format("%s/log_%04d.txt", FOLDER_NAME, i);
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                for (int j = 0; j < LINES_PER_FILE; j++) {
                    String line = "Event " + j + ": server running normally.";
                    if (Math.random() < 0.00005) line = "User login by 99 success.";
                    writer.write(line);
                    writer.newLine();
                }
            } catch (IOException ex) {
                logArea.append("⚠️ Lỗi ghi file: " + fileName + " (" + ex.getMessage() + ")\n");
            }

            if (i % 100 == 0) {
                final int progress = i;
                SwingUtilities.invokeLater(() -> progressBar.setValue(progress));
            }
        }

        logArea.append("✅ Đã tạo thành công " + FILE_COUNT + " file log trong thư mục 'logs'\n");
    } catch (Exception e) {
        logArea.append("❌ Lỗi khi tạo file log: " + e.getMessage() + "\n");
    }

    enableButtons();
}


    // ======= TÌM KIẾM SONG SONG =======
    private void searchKeyword() {
        disableButtons();
        logArea.append("🔍 Đang tìm từ khóa '" + KEYWORD + "'...\n");

        File folder = new File(FOLDER_NAME);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));
        if (files == null) {
            logArea.append("❌ Không tìm thấy thư mục logs!\n");
            enableButtons();
            return;
        }

        progressBar.setMaximum(files.length);
        progressBar.setValue(0);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("ketqua.txt"))) {
            ExecutorService pool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2);
            CountDownLatch latch = new CountDownLatch(files.length);

            for (File file : files) {
                pool.submit(() -> {
                    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                        String line;
                        int lineNum = 0;
                        while ((line = reader.readLine()) != null) {
                            lineNum++;
                            if (line.contains(KEYWORD)) {
                                synchronized (writer) {
                                    writer.write(file.getName() + " - Dòng " + lineNum + ": " + line);
                                    writer.newLine();
                                }
                            }
                        }
                    } catch (Exception ignored) {}
                    SwingUtilities.invokeLater(() -> progressBar.setValue(progressBar.getValue() + 1));
                    latch.countDown();
                });
            }

            latch.await();
            pool.shutdown();
            logArea.append("📁 Kết quả lưu tại file: ketqua.txt\n✅ Hoàn thành tìm kiếm!\n");
        } catch (Exception e) {
            logArea.append("❌ Lỗi: " + e.getMessage() + "\n");
        }

        enableButtons();
    }

    private void disableButtons() {
        btnGenerate.setEnabled(false);
        btnSearch.setEnabled(false);
    }

    private void enableButtons() {
        btnGenerate.setEnabled(true);
        btnSearch.setEnabled(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
