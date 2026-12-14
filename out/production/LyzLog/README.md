
<div align="center">

# LyzLog

**Less noise. More signal.**

A lightweight Java CLI tool for analyzing application logs.

`Java` · `CLI` · `Log Analysis`

</div>

---

### ✳ Overview

LyzLog is a lightweight, dependency-free log analyzer built in Java. It helps turn raw application logs into readable, structured information.

### ⚡ Features

- **Log Parsing** — Extract timestamps, severity levels, and messages.
- **Error Detection** — Identify errors and warnings in log files.
- **Log Summary** — Get a quick breakdown of log activity.
- **Lightweight** — Runs directly from the terminal.

### ⌘ Getting Started

Clone the repository:

```bash
git clone https://github.com/pratik20gb/LyzLog.git
cd LyzLog
```

Compile and run:

```bash
javac LyzLog.java
java LyzLog
```

### ◈ Example

**Input — `app.log`**

```text
2026-12-14 10:30:00 | INFO  | Server started
2026-12-14 10:31:00 | WARN  | High memory usage
2026-12-14 10:32:00 | ERROR | Connection failed
```

**Log summary**

```text
Total Logs : 3
INFO       : 1
WARN       : 1
ERROR      : 1
```

---

<div align="center">

Built by [Pratik Raj](https://pratikraj.website)

</div>
