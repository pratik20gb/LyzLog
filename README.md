# LyzLog

LyzLog is a dependency-free Java CLI that counts log entries by severity and flags malformed lines. Filter by a single level to see how often it occurs while keeping the totals for the whole file.

## Quick start

Install JDK 11 or newer, then clone and compile the project.

```sh
git clone https://github.com/pratik20gb/LyzLog.git
cd LyzLog
javac *.java
```

Save the following example as `app.log` in the project directory. The last line shows how LyzLog handles incomplete entries.

```text
2026-12-14 10:30:00 | INFO  | Server started
2026-12-14 10:31:00 | WARN  | High memory usage
2026-12-14 10:32:00 | ERROR | Connection failed
Incomplete line
```

Run the full report, then filter for errors.

```sh
java -cp . LyzLog app.log
java -cp . LyzLog app.log error
```

The first command counts one entry each for `INFO`, `WARN`, and `ERROR`. The second prints this report.

```text
=== LYZLOG REPORT ===
Total logs: 4
Valid logs: 3
Invalid logs: 1
Matched logs: 1
Filtered out: 2
{ERROR=1}
```

The filter applies only to valid entries. Two valid lines have a different level, so they count as filtered out. The incomplete line counts as invalid in both reports.

## Usage

```text
java -cp . LyzLog <log-file> [level]
```

- Supply a UTF-8 log file. Quote the path if it contains spaces.
- Omit the level to count all valid entries. A level selects exact matches, so `warn` excludes errors.
- The command-line filter accepts any letter case. Levels inside the file must be uppercase.

## Log format

Each line should contain `timestamp | LEVEL | message`.

- Supported levels are `INFO`, `WARN`, `ERROR`, `DEBUG`, and `TRACE`.
- LyzLog trims each field and splits only at the first two pipes. Messages can contain additional pipes.
- The timestamp can be any nonblank text. LyzLog does not validate dates.
- Blank lines, missing or empty fields, and unknown levels count as invalid.

LyzLog reads the entire file into memory before processing it.

## Exit codes

| Code | Meaning |
| --- | --- |
| 0 | Report printed, even if some lines were invalid |
| 1 | File missing or unreadable |
| 2 | Wrong number of arguments or unsupported level |

Built by [Pratik Raj](https://pratikraj.website)
