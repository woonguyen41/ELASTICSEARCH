# ELASTICSEARCH
# Parallel Log Processing Application (Java)

This project is a Java application demonstrating parallel programming techniques (using `ExecutorService` and Threads) to efficiently generate large log files and search for a specific keyword across those files.

The application includes two main parts:
1.  **Log Generation:** Creates 3000 log files, each containing 20,000 lines of random log data.
2.  **Keyword Search:** Searches for a specific keyword in all 3000 files concurrently and saves the results to an output file.

## ✨ Features

* **Concurrency:** Utilizes Java's `ExecutorService` with a fixed thread pool to perform file reading and processing in parallel, significantly speeding up the search process.
* **GUI Interface:** A user-friendly Swing-based graphical interface (`Main.java`) for easy operation.
* **Console Mode:** Separate classes (`GenerateLogs.java` and `FindKeyword.java`) for running the tasks via the command line.
* **Clear Output:** Results are compiled and written to a single file (`ketqua.txt`).
* **Target Keyword:** The default keyword is **`login by 99`**.

## 🖼️ Screenshots

### 1. Generating Log Files

This image shows the GUI after successfully generating 3000 log files.

<img width="686" height="492" alt="tao log" src="https://github.com/user-attachments/assets/8273b33c-3627-45a0-8e2a-b011e8a49777" />


### 2. Parallel Keyword Search

This image shows the GUI during the parallel search process, indicating the progress of reading and processing the files.

<img width="687" height="486" alt="tìm key log 99" src="https://github.com/user-attachments/assets/f415e1f8-8d35-469f-b712-11e802202944" />


## 🚀 How to Run

### Option 1: Using the GUI (Recommended)

1.  **Compile:** Compile `Main.java` along with other required classes.
    ```bash
    javac Main.java
    ```
2.  **Run:** Execute the `Main` class.
    ```bash
    java Main
    ```
3.  **Interface:** Use the buttons in the GUI:
    * Click **"Tạo 3000 File Log"** to generate the `logs` folder with 3000 log files.
    * Click **"Tìm Kiếm Từ Khóa Song Song"** to start the parallel search.

### Option 2: Using the Command Line

#### 1. Generate Log Files

1.  **Compile:**
    ```bash
    javac GenerateLogs.java
    ```
2.  **Run:** This will create the `logs` folder containing 3000 `.txt` files.
    ```bash
    java GenerateLogs
    ```
    *Output:* `✅ Đã tạo xong 3000 file log trong thư mục 'logs'`

#### 2. Perform Parallel Search

1.  **Compile:**
    ```bash
    javac FindKeyword.java
    ```
2.  **Run:** This will search all files in the `logs` folder and save the results to `ketqua.txt`.
    ```bash
    java FindKeyword
    ```
    *Output:* `✅ Đã hoàn thành tìm kiếm. Kết quả được lưu tại: ketqua.txt`

## 📂 Project Structure

| File | Description |
| :--- | :--- |
| `Main.java` | Main class for the **GUI** application. Handles log generation, parallel search logic, and UI updates using Swing. |
| `GenerateLogs.java` | Console class for creating **3000 log files** (20,000 lines each) in the `logs` directory. |
| `FindKeyword.java` | Console class for performing the **parallel keyword search** across all log files. |
| `logs/` | Directory containing the generated log files (`log_0001_11_25.txt`, etc.). |
| `ketqua.txt` | Output file containing all found lines from the search. |

## ⚙️ Implementation Details (Parallelism)

The core parallel logic is implemented using a fixed-size thread pool in the `searchInFile` method (or the corresponding logic in `Main.java`):

* **Fixed Thread Pool:** An `ExecutorService` is created with `Executors.newFixedThreadPool(8)`. This limits the number of files being processed simultaneously, balancing performance with system resource utilization.
* **Task Submission:** For every log file, a task is submitted to the thread pool. Each task involves:
    1.  Opening and reading a single log file line by line.
    2.  Checking each line for the `KEYWORD`.
    3.  Adding any found results to a thread-safe list or using synchronized writing.
* **Synchronization:** Mechanisms like `CountDownLatch` (in `Main.java` for GUI) or `executor.awaitTermination()` (in `FindKeyword.java` for Console) are used to ensure the main program waits for all parallel tasks to complete before compiling the final result and shutting down the executor.

  ## 👤 Author

**[Nguyen Duc Manh]**
