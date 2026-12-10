package com.github.chanchaltripathi.receipt;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ClientCleanupDemoTest {
    private final TestDataReceipt receipt = new TestDataReceipt();

    @Test
    public void clientDeleted() {
        Set<String> clients = new HashSet<>();
        clients.add("CL-1041");
        var entry = receipt.recordCreated("clientDeleted", "demo", "Client", "CL-1041");

        assertTrue(clients.remove("CL-1041"));
        entry.cleanupSucceeded();
        assertTrue(clients.isEmpty());
    }

    @Test(expectedExceptions = AssertionError.class,
          expectedExceptionsMessageRegExp = ".*Client status mismatch.*")
    public void clientStatusMismatch() {
        Set<String> clients = new HashSet<>();
        clients.add("CL-1042");
        var entry = receipt.recordCreated("clientStatusMismatch", "demo", "Client", "CL-1042");

        try {
            assertEquals("Draft", "Active", "Client status mismatch");
        } finally {
            try {
                // Simulate the existing delete operation timing out.
                deleteClientWithTimeout();
            } catch (IOException timeout) {
                entry.cleanupFailed();
                assertTrue(clients.contains("CL-1042"));
            }
        }
    }

    @Test
    public void cleanupSkipped() {
        Set<String> clients = new HashSet<>();
        clients.add("CL-1043");
        receipt.recordCreated("cleanupSkipped", "demo", "Client", "CL-1043");
        assertTrue(clients.contains("CL-1043"));
    }

    @AfterSuite(alwaysRun = true)
    public void writeReceipt() throws IOException {
        receipt.writeHtml(Path.of("target", "test-data-receipt.html"));
    }

    private void deleteClientWithTimeout() throws IOException {
        throw new IOException("Simulated client delete timeout");
    }
}
