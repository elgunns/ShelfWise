ShelfWise Library Management System
CSCI 1202 Programming Principles II - Fall 2026 - Team 11

Team members:
  - Elgun Atayev, 20561
  - Elvin Garabeyli, 23202
  - Aysun Hasanova, 15922

Requirements: JDK 17 or later.

Compile (Linux / macOS / Git Bash):
  javac -d out $(find src -name "*.java")

Compile (Windows cmd):
  dir /s /b src\*.java > sources.txt
  javac -d out @sources.txt

Run:
  java -cp out shelfwise.Main
  java -cp out shelfwise.Main library_save.txt
