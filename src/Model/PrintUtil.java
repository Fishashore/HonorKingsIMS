package Model;
public class PrintUtil {
    // 打印大标题
    public static void printTitle(String text) {
        System.out.println("\n===== " + text + " =====");
    }
    // 打印分割横线
    public static void printLine() {
        System.out.println("----------------------------------------");
    }
    // 成功提示
    public static void printSuccess(String text) {
        System.out.println("[Success] " + text);
    }
    // 错误提示
    public static void printError(String text) {
        System.out.println("[Error] " + text);
    }
}