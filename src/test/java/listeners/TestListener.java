package listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;
import utils.ScreenshotUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class TestListener implements ITestListener {

    private static final StringBuilder rows = new StringBuilder();
    private static int passed, failed, skipped;

    @Override
    public void onTestSuccess(ITestResult result) {
        passed++;
        addRow(result, "PASS", "#1a7f37", "");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failed++;
        String image = "";

        if (result.getInstance() instanceof BaseTest) {
            WebDriver driver = ((BaseTest) result.getInstance()).driver;
            if (driver != null) {
                try {
                    // 1) الـ screenshot في الفولدر زي الأول
                    ScreenshotUtils.takeScreenshot(driver, result.getMethod().getMethodName());
                    // 2) نسخة جوه الريبورت
                    String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                    image = "<details><summary>Screenshot</summary><img style='max-width:600px' "
                            + "src='data:image/png;base64," + base64 + "'></details>";
                } catch (Exception e) {
                    System.out.println("Screenshot failed: " + e.getMessage());
                }
            }
        }
        addRow(result, "FAIL", "#c62828", image);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        skipped++;
        addRow(result, "SKIP", "#b26a00", "");
    }

    @Override
    public void onFinish(ITestContext context) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        String html = "<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Test Report</title>"
                + "<style>body{font-family:Arial;margin:24px}table{border-collapse:collapse;width:100%}"
                + "td,th{border:1px solid #ddd;padding:8px;text-align:left;vertical-align:top}"
                + "th{background:#f4f4f4}</style></head><body>"
                + "<h2>Test Report - " + time + "</h2>"
                + "<p>Total: " + (passed + failed + skipped) + " | Passed: " + passed
                + " | Failed: " + failed + " | Skipped: " + skipped + "</p>"
                + "<table><tr><th>Class</th><th>Test</th><th>TC ID</th><th>Status</th>"
                + "<th>Time (s)</th><th>Details</th></tr>" + rows + "</table></body></html>";
        try {
            Path report = Paths.get("reports", "report.html");
            Files.createDirectories(report.getParent());
            Files.write(report, html.getBytes(StandardCharsets.UTF_8));
            System.out.println("Report: " + report.toAbsolutePath());
            if (java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop.getDesktop().browse(report.toAbsolutePath().toUri());
            }
        } catch (IOException e) {
            System.out.println("Failed to write report: " + e.getMessage());
        }
    }

    private void addRow(ITestResult result, String status, String color, String extra) {
        String tcId = "";
        for (Object p : result.getParameters()) {
            if (p instanceof Map && ((Map<?, ?>) p).get("tcId") != null) {
                tcId = String.valueOf(((Map<?, ?>) p).get("tcId"));
            }
        }
        String error = "";
        if (result.getThrowable() != null) {
            error = escape(String.valueOf(result.getThrowable().getMessage()).split("Build info")[0]);
        }
        rows.append("<tr><td>").append(result.getTestClass().getRealClass().getSimpleName())
                .append("</td><td>").append(result.getMethod().getMethodName())
                .append("</td><td>").append(escape(tcId))
                .append("</td><td style='color:").append(color).append("'><b>").append(status)
                .append("</b></td><td>").append((result.getEndMillis() - result.getStartMillis()) / 1000.0)
                .append("</td><td>").append(error).append(extra).append("</td></tr>");
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println(">>> Listener started, folder: " + System.getProperty("user.dir"));
    }

    private String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}