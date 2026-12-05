
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class ReportGenerator {

    public static void main(String[] args) throws Exception {

        if (args.length < 2) {
            System.out.println(
                "Usage: java ReportGenerator <output-file> <xml-folder-1> [xml-folder-2]"
            );
            return;
        }

        File outputFile = new File(args[0]);

        int total = 0;
        int passed = 0;
        int failed = 0;
        int skipped = 0;

        StringBuilder testRows = new StringBuilder();

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        factory.setFeature(
            XMLConstants.FEATURE_SECURE_PROCESSING, true
        );

        factory.setFeature(
            "http://apache.org/xml/features/disallow-doctype-decl", true
        );

        factory.setFeature(
            "http://xml.org/sax/features/external-general-entities", false
        );

        factory.setFeature(
            "http://xml.org/sax/features/external-parameter-entities", false
        );

        factory.setXIncludeAware(false);
        factory.setExpandEntityReferences(false);

        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");

        for (int folderIndex = 1;
                folderIndex < args.length;
                folderIndex++) {

            File reportFolder = new File(args[folderIndex]);

            if (!reportFolder.isDirectory()) {
                throw new IllegalArgumentException(
                    "Report folder not found: " + reportFolder
                );
            }

            File[] xmlFiles = reportFolder.listFiles(
                (dir, name) ->
                    name.startsWith("TEST-") && name.endsWith(".xml")
            );

            if (xmlFiles == null || xmlFiles.length == 0) {
                throw new IllegalStateException(
                    "No Surefire XML report files found in: "
                    + reportFolder
                );
            }

            Arrays.sort(xmlFiles);

            String source = getSourceName(reportFolder);

            for (File xmlFile : xmlFiles) {

                Document document = factory
                        .newDocumentBuilder()
                        .parse(xmlFile);

                NodeList tests =
                        document.getElementsByTagName("testcase");

                for (int i = 0; i < tests.getLength(); i++) {

                    Element test = (Element) tests.item(i);

                    String name = test.getAttribute("name");
                    String className = test.getAttribute("classname");
                    String duration = test.getAttribute("time");

                    total++;

                    String status;
                    String badgeClass;

                    if (test.getElementsByTagName("failure").getLength() > 0
                            || test.getElementsByTagName("error").getLength() > 0) {

                        failed++;
                        status = "FAIL";
                        badgeClass = "fail";

                    } else if (
                        test.getElementsByTagName("skipped").getLength() > 0
                    ) {

                        skipped++;
                        status = "SKIP";
                        badgeClass = "skip";

                    } else {

                        passed++;
                        status = "PASS";
                        badgeClass = "pass";
                    }

                    String displayName = className.isEmpty()
                            ? name
                            : className + " - " + name;

                    testRows.append("<tr><td>")
                        .append(escape(source))
                        .append("</td><td>")
                        .append(escape(displayName))
                        .append("</td><td><span class='badge ")
                        .append(badgeClass)
                        .append("'>")
                        .append(status)
                        .append("</span></td><td>")
                        .append(escape(duration))
                        .append(" seconds</td></tr>");
                }
            }
        }

        int passRate = total == 0
                ? 0
                : (passed * 100 / total);

        String html = """
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport"
                      content="width=device-width, initial-scale=1">

                <title>QA Automation Dashboard</title>

                <style>

                    * {
                        box-sizing: border-box;
                    }

                    body {
                        margin: 0;
                        padding: 35px;
                        font-family: Arial, sans-serif;
                        background: #f1f5f9;
                        color: #1e293b;
                    }

                    .container {
                        max-width: 1200px;
                        margin: auto;
                    }

                    h1 {
                        margin-bottom: 5px;
                    }

                    .subtitle {
                        color: #64748b;
                        margin-bottom: 30px;
                    }

                    .cards {
                        display: grid;
                        grid-template-columns: repeat(4, 1fr);
                        gap: 18px;
                    }

                    .card {
                        background: white;
                        padding: 24px;
                        border-radius: 12px;
                        box-shadow: 0 2px 8px #0000000a;
                    }

                    .card p {
                        color: #64748b;
                        margin: 0 0 12px;
                    }

                    .number {
                        font-size: 32px;
                        font-weight: bold;
                    }

                    .green {
                        color: #16a34a;
                    }

                    .red {
                        color: #dc2626;
                    }

                    .blue {
                        color: #2563eb;
                    }

                    .progress {
                        height: 10px;
                        background: #e2e8f0;
                        border-radius: 20px;
                        overflow: hidden;
                        margin-top: 12px;
                    }

                    .progress-bar {
                        height: 100%;
                        background: #16a34a;
                    }

                    .section {
                        background: white;
                        margin-top: 25px;
                        padding: 24px;
                        border-radius: 12px;
                        box-shadow: 0 2px 8px #0000000a;
                    }

                    .table-wrapper {
                        overflow-x: auto;
                    }

                    table {
                        width: 100%;
                        border-collapse: collapse;
                        min-width: 650px;
                    }

                    th, td {
                        padding: 14px;
                        text-align: left;
                        border-bottom: 1px solid #e2e8f0;
                    }

                    th {
                        color: #64748b;
                        font-size: 13px;
                    }

                    .badge {
                        padding: 5px 11px;
                        border-radius: 20px;
                        font-size: 12px;
                        font-weight: bold;
                    }

                    .pass {
                        background: #dcfce7;
                        color: #15803d;
                    }

                    .fail {
                        background: #fee2e2;
                        color: #b91c1c;
                    }

                    .skip {
                        background: #fef3c7;
                        color: #92400e;
                    }

                    @media (max-width: 700px) {

                        body {
                            padding: 15px;
                        }

                        .cards {
                            grid-template-columns: repeat(2, 1fr);
                        }

                    }

                </style>

            </head>

            <body>

                <div class="container">

                    <h1>QA Automation Dashboard</h1>

                    <p class="subtitle">
                        Combined API and UI Test Execution Summary
                    </p>

                    <div class="cards">

                        <div class="card">
                            <p>Total Tests</p>
                            <div class="number blue">__TOTAL__</div>
                        </div>

                        <div class="card">
                            <p>Passed</p>
                            <div class="number green">__PASSED__</div>
                        </div>

                        <div class="card">
                            <p>Failed</p>
                            <div class="number red">__FAILED__</div>
                        </div>

                        <div class="card">
                            <p>Skipped</p>
                            <div class="number">__SKIPPED__</div>
                        </div>

                    </div>

                    <div class="section">

                        <strong>
                            Pass Rate: __PASS_RATE__%
                        </strong>

                        <div class="progress">
                            <div class="progress-bar"
                                 style="width:__PASS_RATE__%">
                            </div>
                        </div>

                    </div>

                    <div class="section">

                        <h2>Test Case Results</h2>

                        <div class="table-wrapper">

                            <table>

                                <thead>
                                    <tr>
                                        <th>Test Source</th>
                                        <th>Test Name</th>
                                        <th>Status</th>
                                        <th>Duration</th>
                                    </tr>
                                </thead>

                                <tbody>
                                    __TEST_ROWS__
                                </tbody>

                            </table>

                        </div>

                    </div>

                </div>

            </body>

            </html>
            """;

        html = html.replace("__TOTAL__", String.valueOf(total))
                   .replace("__PASSED__", String.valueOf(passed))
                   .replace("__FAILED__", String.valueOf(failed))
                   .replace("__SKIPPED__", String.valueOf(skipped))
                   .replace("__PASS_RATE__", String.valueOf(passRate))
                   .replace("__TEST_ROWS__", testRows.toString());

        Path outputPath = outputFile.toPath();

        if (outputPath.getParent() != null) {
            Files.createDirectories(outputPath.getParent());
        }

        Files.writeString(outputPath, html);

        System.out.println("Total Tests: " + total);
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Skipped: " + skipped);
        System.out.println("Pass Rate: " + passRate + "%");

        System.out.println(
            "HTML Dashboard generated: " + outputPath
        );
    }

    private static String getSourceName(File reportFolder) {

        File targetFolder = reportFolder.getParentFile();

        if (targetFolder == null
                || targetFolder.getParentFile() == null) {
            return reportFolder.getName();
        }

        String projectName =
                targetFolder.getParentFile().getName();

        return projectName
                .replace("-", " ")
                .toUpperCase();
    }

    private static String escape(String value) {

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
