# JVM Basics — A Simple Guide

## What is JDK, JRE, and JVM?

Think of these three as nested layers, each building on the one inside it:

```
┌─────────────────────────────────────┐
│              JDK                    │
│  (Java Development Kit)             │
│                                     │
│   ┌─────────────────────────────┐   │
│   │           JRE               │   │
│   │  (Java Runtime Environment) │   │
│   │                             │   │
│   │   ┌─────────────────────┐   │   │
│   │   │        JVM          │   │   │
│   │   │  (Java Virtual      │   │   │
│   │   │   Machine)          │   │   │
│   │   └─────────────────────┘   │   │
│   └─────────────────────────────┘   │
└─────────────────────────────────────┘
```

### JVM — Java Virtual Machine

The JVM is the engine that actually **runs** Java programs. It is a virtual (software-based) computer that sits on top of your real operating system. When you execute a Java program, the JVM reads the compiled `.class` file and carries out the instructions. The key point is that the JVM is different for every operating system (Windows, macOS, Linux each have their own JVM), but they all understand the same instruction format — bytecode.

### JRE — Java Runtime Environment

The JRE is the JVM plus a large collection of **standard libraries** (pre-written code for common tasks like reading files, networking, displaying text, etc.). If you only want to *run* Java programs — not write or compile them — you just need the JRE.

### JDK — Java Development Kit

The JDK is the JRE plus **developer tools**, most importantly the Java compiler (`javac`). If you want to *write and compile* Java programs, you need the JDK. It is the full package used by developers.

| | Can run Java programs | Can compile Java source code |
|--|--|--|
| **JVM** | ✅ (core engine) | ❌ |
| **JRE** | ✅ | ❌ |
| **JDK** | ✅ | ✅ |

---

## What is Bytecode?

When you write Java source code (`.java` files), a computer cannot execute it directly — your CPU does not speak Java. So the Java compiler (`javac`) translates your source code into an intermediate format called **bytecode**, stored in `.class` files.

Bytecode is not the native machine code of any specific CPU. Instead, it is a compact, universal set of instructions designed specifically for the JVM to understand. You can think of bytecode as a kind of "universal language" — not tied to any one operating system or processor.

When you run a Java program, the JVM reads the bytecode and either **interprets** it (translates it on the fly, instruction by instruction) or **compiles** it further to native machine code using a technique called Just-In-Time (JIT) compilation, for better speed.

### Source Code → Bytecode → Execution

```
HelloWorld.java   →   javac   →   HelloWorld.class   →   java (JVM)   →   Output
 (you write this)    (compiler)    (bytecode)             (runs it)
```

---

## What Does "Write Once, Run Anywhere" Mean?

"Write Once, Run Anywhere" (WORA) is Java's most famous promise. It means you write and compile your Java program **one time**, and the resulting `.class` bytecode file can run on **any device or operating system** that has a JVM installed — without any changes.

Before Java, if you wrote a program for Windows, you typically had to rewrite or recompile significant portions of it to make it work on Linux or macOS, because each OS has different system calls, file structures, and machine code formats. Java sidesteps this problem because your code never talks directly to the OS. It always talks to the JVM, and the JVM handles all the OS-specific details underneath.

The JVM itself is platform-specific — there are separate JVM builds for Windows, macOS, Linux, and many other systems. But your bytecode is not. A `HelloWorld.class` compiled on a Windows machine will run without modification on a Linux server or a macOS laptop. This made Java enormously popular for enterprise software and is still one of its core advantages today.

---

## Summary

| Term | One-line definition |
|------|-------------------|
| **JVM** | The engine that executes Java bytecode on your machine |
| **JRE** | JVM + standard libraries; everything needed to *run* Java apps |
| **JDK** | JRE + compiler tools; everything needed to *develop* Java apps |
| **Bytecode** | Compiled, platform-neutral instructions stored in `.class` files |
| **Write Once, Run Anywhere** | Bytecode runs on any OS that has a JVM, unchanged |
