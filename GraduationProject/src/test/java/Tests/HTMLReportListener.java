
package Tests;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HTMLReportListener implements ITestListener {

    private static final StringBuilder report = new StringBuilder();

    private static int passed = 0;
    private static int failed = 0;
    private static int skipped = 0;

    private void addResult(ITestResult result, String status) {

        String testName = result.getMethod().getMethodName();
        String duration = String.valueOf(
                result.getEndMillis() - result.getStartMillis()
        );

        report.append("<tr>")
                .append("<td>").append(testName).append("</td>")
                .append("<td>").append(status).append("</td>")
                .append("<td>").append(duration).append(" ms</td>")
                .append("</tr>");

    }

    @Override
    public void onTestSuccess(ITestResult result) {
        passed++;
        addResult(result, "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failed++;
        addResult(result, "FAIL");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        skipped++;
        addResult(result, "SKIP");
    }

    @Override
    public void onFinish(ITestContext context) {

        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>LaraGym Test Report</title>
                    <style>
                        body {
                            font-family: Arial;
                            background: #f4f6f9;
                            padding: 30px;
                        }
                        h1 { color: #222; }
                        table {
                            width: 100%;
                            border-collapse: collapse;
                            background: white;
                        }
                        th, td {
                            padding: 12px;
                            border: 1px solid #ddd;
                            text-align: center;
                        }
                        th {
                            background: #222;
                            color: white;
                        }
                        .summary {
                            margin-bottom: 20px;
                            font-size: 18px;
                        }
                    </style>
                </head>
                <body>
                    <h1>LaraGym Automation Test Report</h1>

                    <div class="summary">
                        Passed: %d |
                        Failed: %d |
                        Skipped: %d
                    </div>

                    <table>
                        <tr>
                            <th>Test Case</th>
                            <th>Status</th>
                            <th>Duration</th>
                        </tr>
                        %s
                    </table>
                </body>
                </html>
                """.formatted(passed, failed, skipped, report);

        try {
            java.nio.file.Files.createDirectories(
                    java.nio.file.Path.of("test-output")
            );

            try (FileWriter writer =
                         new FileWriter("test-output/LaraGymReport.html")) {
                writer.write(html);
            }

            System.out.println("HTML Report Generated Successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
