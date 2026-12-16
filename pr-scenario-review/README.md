# PR Scenario Review

PR Scenario Review turns a pull request diff and its acceptance criteria into a short checklist for QA engineers and developers. Each suggestion shows matching changed lines when the app finds them.

[Open PR Scenario Review](https://chanchal-tripathi.github.io/pr-scenario-review/)

## Try the billing demo

Click **Try billing example** to load a sample diff and acceptance criteria. The demo suggests checking billing on the day before, the day of, and the day after an account’s termination effective date. Expand a file and line reference to see the changed code.

## Review your own pull request

1. Paste a unified diff with file headers and `@@` hunk markers.
2. Enter one acceptance criterion per line.
3. Click **Generate scenarios** and review the suggested checks and changed-line references.

The app shows up to six criteria and uses keyword matching to suggest relevant lines. Verify those references against the diff as part of your review. It runs in your browser. You can also download [index.html](index.html) and open it locally.

## Contributor

[Chanchal Tripathi](https://github.com/Chanchal-Tripathi)
