# Java A2 — programming level 2 (Domein A Level 2)

Console exercises in three packages: `Final` (Fibonacci, string
cleanup), `oefening8`, `practiceassignments` (functions/helpers) and
`practicefinal` (multiplication/factorial mains). No external libraries.

## What the assignment was

Domein A Level 2 continuation (no module PDF in this folder): the
`practiceassignments` package drills methods/helpers (console input,
counting characters, max/number checks, string reversal, squaring),
`oefening8` a small exercise set, and `Final`/`practicefinal` the
closing assignments — a Fibonacci sequence generator and
`Opdracht2`, a string-cleanup exercise (strip `* ? ® "` characters).

## Stack after modernization

- Temurin JDK 25 (see `..\SDK\temurin-jdk-25.0.5.1+2`)
- One encoding fix: `src\Final\Opdracht2.java` was windows-1252 (two `®`
  bytes) and failed JDK 18+ UTF-8-default compilation with
  “unmappable character” errors. It is now saved as UTF-8 (no BOM);
  compiles clean with no `-encoding` flag.

## Run

```powershell
..\SDK\temurin-jdk-25.0.5.1+2\bin\javac.exe -d out\classes (Get-ChildItem src -Recurse -Filter *.java).FullName
..\SDK\temurin-jdk-25.0.5.1+2\bin\java.exe -cp out\classes Final.Fibanacci
```

## Verify

`Final.Fibanacci` prints the Fibonacci sequence; `Final.Opdracht2`
strips `* ? ® "` characters from its demo sentence.
