package Model;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileIOUtil {
    // 追加/覆盖写入单行文本
    public static void writeLine(String filePath, String content, boolean append) {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(filePath, append), StandardCharsets.UTF_8)
        )) {
            bw.write(content);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("文件写入失败：" + e.getMessage());
        }
    }

    // 批量写入多行（导出报表用）
    public static void writeLines(String filePath, List<String> lines, boolean append) {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(filePath, append), StandardCharsets.UTF_8)
        )) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("批量写入失败：" + e.getMessage());
        }
    }

    // 读取整个文件字符串
    public static String readFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)
        )) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
        return sb.toString();
    }
}