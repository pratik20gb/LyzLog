# LyzLog

A Java command-line tool for counting application logs by severity. LyzLog reads one line at a time, flags malformed records in the summary, and lets you filter by level.

## Quick start

With a JDK installed, run these commands from the repository root.

```sh
javac *.java
java LyzLog sample.log
java LyzLog sample.log ERROR
```

The sample contains 25 lines, including five intentionally invalid records. Filtering for errors gives this report.

```text
  LYZLOG / ANALYSIS REPORT
  --------------------------------
  Total logs                   25
  Valid logs                   20
  Invalid logs                  5
  Matched logs                  4
  Filtered out                 16

  LEVEL DISTRIBUTION
  --------------------------------
  ERROR                         4
  --------------------------------
  Analysis complete.
```

## Analyze your own logs

```sh
java LyzLog <file> [level]
```

Omit the level to count all valid records. The command-line filter accepts uppercase or lowercase names.

Use one record per line with three fields separated by pipes.

```text
09:00:01 | INFO | Application started
09:00:15 | ERROR | Connection failed | Retry required
```

- Use uppercase levels in the file. Supported values are `INFO`, `WARN`, `ERROR`, `DEBUG` and `TRACE`.
- All three fields must contain text. LyzLog checks that the timestamp is present but does not verify its format.
- Only the first two pipes separate fields. Additional pipes stay in the message.

LyzLog validates each record before applying the filter. **Filtered out** counts valid records at other levels. Invalid records are counted separately.

## Exit codes

| Code | Meaning |
| --- | --- |
| `0` | Analysis completed, even if some records were invalid |
| `1` | File missing or unreadable |
| `2` | Invalid argument count or unsupported filter |