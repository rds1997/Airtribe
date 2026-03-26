# Java Setup Instructions

## JDK Version Used

```
openjdk version "21.0.10" 2026-01-20
OpenJDK Runtime Environment (build 21.0.10+7-Ubuntu-124.04)
OpenJDK 64-Bit Server VM (build 21.0.10+7-Ubuntu-124.04, mixed mode, sharing)
```

**JDK:** OpenJDK 21 (LTS — Long Term Support)
**Platform:** Ubuntu 24.04 (Linux x86_64)

---

## Installation Steps

### Step 1 — Install the JDK

On Ubuntu/Debian systems, install OpenJDK 21 with:

```bash
sudo apt-get update
sudo apt-get install -y openjdk-21-jdk
```

### Step 2 — Verify the installation

```bash
java -version
javac -version
```

Expected output:

```
openjdk version "21.0.10" 2026-01-20
OpenJDK Runtime Environment (build 21.0.10+7-Ubuntu-124.04)
OpenJDK 64-Bit Server VM (build 21.0.10+7-Ubuntu-124.04, mixed mode, sharing)
javac 21.0.10
```

### Step 3 — (Optional) Set JAVA_HOME

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH
```

Add these lines to `~/.bashrc` or `~/.profile` to make them permanent.

---

## Hello World Program

### Source Code

Create a file named `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

### Compile

```bash
javac HelloWorld.java
```

This produces a `HelloWorld.class` file containing **bytecode** — the compiled form the JVM understands.

### Run

```bash
java HelloWorld
```

### Output

```
Hello, World!
```

---

## Terminal Session Walkthrough

Below is a full terminal session showing the compile-and-run workflow:

```
$ javac HelloWorld.java

$ java HelloWorld
Hello, World!
```

### What happened behind the scenes?

| Step | Tool | Action |
|------|------|--------|
| 1 | `javac` | Compiled `HelloWorld.java` → `HelloWorld.class` (bytecode) |
| 2 | `java` | JVM loaded `HelloWorld.class` and executed the `main` method |
| 3 | JVM | Called `System.out.println`, which printed to the terminal |

---

## Quick Reference

| Command | Purpose |
|---------|---------|
| `java -version` | Check Java runtime version |
| `javac -version` | Check Java compiler version |
| `javac File.java` | Compile a `.java` source file |
| `java ClassName` | Run a compiled class (no `.class` extension) |
| `echo $JAVA_HOME` | Check the JDK installation path |
