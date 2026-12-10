package com.github.chanchaltripathi.receipt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class TestDataReceipt {
    private final Queue<Entry> entries = new ConcurrentLinkedQueue<>();

    public Entry recordCreated(String test, String environment, String type, String id) {
        Entry entry = new Entry(test, environment, type, id);
        entries.add(entry);
        return entry;
    }

    public void writeHtml(Path output) throws IOException {
        StringBuilder rows = new StringBuilder();
        for (Entry entry : entries) {
            rows.append("<tr>");
            appendCell(rows, entry.test);
            appendCell(rows, entry.environment);
            appendCell(rows, entry.type);
            appendCell(rows, entry.id);
            CleanupStatus status = entry.status;
            rows.append("<td class=\"").append(status.name()).append("\">")
                    .append(status.label).append("</td></tr>\n");
        }

        String html = """
                <!doctype html>
                <html lang="en">
                <meta charset="utf-8">
                <meta name="viewport" content="width=device-width, initial-scale=1">
                <title>Test Data Receipt</title>
                <style>
                  body { font: 1rem system-ui, sans-serif; margin: 3rem auto; padding: 0 1rem;
                         max-width: 62rem; color: #17233a; background: #f6f8fc; }
                  .table { overflow-x: auto; }
                  table { width: 100%%; border-collapse: collapse; background: white; }
                  th, td { text-align: left; padding: .85rem; border-bottom: 1px solid #dbe2ec; }
                  th { color: white; background: #243457; }
                  .SUCCEEDED { color: #14623c; font-weight: 650; }
                  .FAILED { color: #9e1f2e; font-weight: 650; }
                  .NOT_ATTEMPTED { color: #7a4c00; font-weight: 650; }
                </style>
                <main>
                  <h1>Test Data Receipt</h1>
                  <p>Review records marked Failed or Not attempted to see if they still need cleanup.</p>
                  <div class="table"><table aria-label="Records created by tests">
                    <thead><tr><th scope="col">Test</th><th scope="col">Environment</th>
                    <th scope="col">Record type</th><th scope="col">Record ID</th>
                    <th scope="col">Cleanup</th></tr></thead>
                    <tbody>%s</tbody>
                  </table></div>
                </main>
                </html>
                """.formatted(rows);
        Files.createDirectories(output.toAbsolutePath().getParent());
        Files.writeString(output, html);
    }

    private static void appendCell(StringBuilder row, String value) {
        row.append("<td>").append(value.replace("&", "&amp;")
                .replace("<", "&lt;").replace(">", "&gt;")).append("</td>");
    }

    private enum CleanupStatus {
        SUCCEEDED("Succeeded"),
        FAILED("Failed"),
        NOT_ATTEMPTED("Not attempted");

        private final String label;

        CleanupStatus(String label) {
            this.label = label;
        }
    }

    public static final class Entry {
        private final String test;
        private final String environment;
        private final String type;
        private final String id;
        private volatile CleanupStatus status = CleanupStatus.NOT_ATTEMPTED;

        private Entry(String test, String environment, String type, String id) {
            this.test = test;
            this.environment = environment;
            this.type = type;
            this.id = id;
        }

        public void cleanupSucceeded() {
            status = CleanupStatus.SUCCEEDED;
        }

        public void cleanupFailed() {
            status = CleanupStatus.FAILED;
        }
    }
}
