# Java Port Scanner

A lightweight, multithreaded TCP port scanner built in Java with custom port range validation and basic banner grabbing.

## Features
- **Multithreaded Scanning:** Uses `ExecutorService` with a fixed thread pool of 100 threads for fast concurrent scanning.
- **Custom Port Ranges:** Supports scanning a full range (`1-65535`), a custom range (`1-1024`), or a single port (`80`).
  Pressing Enter defaults to `1-65535`.
- **Banner Grabbing:** Reads the initial response from open services (with a 500ms read timeout) and sends
  a minimal `HEAD` request to HTTP ports (`80`, `8080`, `8000`).
- **Input Validation:** Checks port bounds (`1-65535`), prevents reversed ranges, and handles invalid formats cleanly.
- **Safe Resource Management:** Uses try-with-resources to automatically close every socket.

## How to Run

### Prerequisites
- Java Development Kit (JDK) installed.

### Steps
1. Compile the file:
   ```bash
   javac port_scanner_v2.java
   Run the scanner:

Bash
java port_scanner_v2
Enter the target host/IP (e.g., 127.0.0.1) and your desired port range when prompted.

(Note: If you kept package apple.java; at the top of the file, remove that line first before compiling as a standalone file.)

Disclaimer
This tool is created for educational purposes and authorized network testing only. Always ensure you have explicit permission before
scanning any network or host you do not own.
