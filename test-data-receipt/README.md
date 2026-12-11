# Test Data Receipt

A small Java library that records test-created data and shows which records may need cleanup.

Created by [Chanchal Tripathi](https://github.com/Chanchal-Tripathi). Reports include this credit in the footer.

## Run the TestNG demo

Install JDK 17 or newer and Maven. Open a terminal in this folder.

On Windows, run the demo script:

```powershell
.\demo.cmd
```

On macOS or Linux, run `mvn test` from this folder.

Open `target/test-data-receipt.html` in your browser. The report includes the test name, environment, record type, ID, and cleanup outcome.

| Record | Expected cleanup status |
| --- | --- |
| CL-1041 | Succeeded |
| CL-1042 | Failed |
| CL-1043 | Not attempted |

The second scenario simulates a UI assertion failure and a cleanup timeout. TestNG expects the assertion failure, so the demo suite stays green. The records exist only in the demo's memory.

## Connect it to your framework

1. Create one `TestDataReceipt` for the suite.
2. Call `recordCreated(testName, environment, recordType, recordId)` immediately after the create operation succeeds. Keep the returned entry with that test invocation.
3. Run your existing cleanup in teardown. Mark the entry successful when the delete is confirmed, or failed when deletion fails. An untouched entry is reported as Not attempted.
4. Call `writeHtml` after all tests and teardown finish. Use a different output path for each suite or process when they run independently.

The receipt records outcomes from the caller. It keeps entries in memory until you export the report, so an interrupted JVM can lose receipts before export. Use test identifiers suitable for sharing in a report.
