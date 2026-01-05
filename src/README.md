# 🏦 Thread-Safe Banking System

A Java demonstration of **thread synchronization** to prevent data inconsistency in concurrent banking operations.

## 📋 Table of Contents
- [Problem Statement](#-problem-statement)
- [Solution](#-solution)
- [Project Structure](#-project-structure)
- [How It Works](#-how-it-works)
- [Installation & Usage](#-installation--usage)
- [Expected Output](#-expected-output)
- [Key Concepts](#-key-concepts)
- [Learning Objectives](#-learning-objectives)

---

## 🎯 Problem Statement

### The Race Condition Scenario

When multiple threads perform operations on a shared bank account simultaneously, **data inconsistency** can occur:

```
Thread-1 reads balance: $1000
Thread-2 reads balance: $1000 (simultaneously)
Thread-1 deposits $500 → writes $1500
Thread-2 deposits $300 → writes $1300
Expected: $1800 | Actual: $1300 ❌ ($500 lost!)
```

**Without synchronization**, concurrent deposits and withdrawals can lead to:
- ❌ Lost updates
- ❌ Incorrect balance calculations
- ❌ Data corruption
- ❌ Financial discrepancies

---

## ✅ Solution

This project uses **synchronized methods** to ensure thread safety:

- **Mutual Exclusion**: Only one thread can execute a synchronized method at a time
- **Lock Mechanism**: Each thread must acquire the object's lock before proceeding
- **Data Integrity**: Operations complete atomically without interference

### Design Philosophy

> **"Synchronize where the data lives, not where the threads live."**

Synchronization is implemented in the **model class** (`BankAccount`) rather than the `Runnable` class, following best practices for encapsulation and thread safety.

---

## 📁 Project Structure

```
src/
├── com/
│   ├── model/
│   │   ├── BankAccount.java         # Thread-safe account model
│   │   └── TransactionType.java     # Enum for transaction types
│   ├── service/
│   │   └── TransactionTask.java     # Runnable implementation
│   └── driver/
│       └── Main.java                 # Entry point
```

### Class Responsibilities

| Class | Responsibility |
|-------|----------------|
| `BankAccount` | Manages account state with synchronized operations |
| `TransactionType` | Defines operation types (DEPOSIT/WITHDRAW) |
| `TransactionTask` | Implements thread execution logic |
| `Main` | Creates threads and simulates concurrent transactions |

---

## 🔧 How It Works

### 1. **BankAccount.java** (Model - Thread-Safe)

```java
public synchronized void deposit(long amount) {
    // Only one thread can execute this at a time
    balance += amount;
}

public synchronized void withdraw(long amount) {
    // Protected by the same lock
    if (balance >= amount) {
        balance -= amount;
    }
}
```

**Key Features:**
- ✅ Synchronized methods ensure mutual exclusion
- ✅ Insufficient balance validation
- ✅ Detailed logging for transaction tracking

### 2. **TransactionType.java** (Enum)

```java
public enum TransactionType {
    DEPOSIT,
    WITHDRAW
}
```

Provides type-safe operation classification.

### 3. **TransactionTask.java** (Service - Runnable)

```java
public void run() {
    if (transactionType == TransactionType.DEPOSIT) {
        bankAccount.deposit(amount);
    } else {
        bankAccount.withdraw(amount);
    }
}
```

**Note:** No synchronization here because the `BankAccount` methods are already synchronized.

### 4. **Main.java** (Driver)

```java
BankAccount bankAccount1 = new BankAccount(1, 30000);

Thread t1 = new Thread(new TransactionTask(bankAccount1, 2000, DEPOSIT));
Thread t2 = new Thread(new TransactionTask(bankAccount1, 2000, WITHDRAW));
Thread t3 = new Thread(new TransactionTask(bankAccount1, 2000, DEPOSIT));

t1.start();
t2.start();
t3.start();
```

All threads share the **same** `BankAccount` object, competing for its lock.

---

## 🚀 Installation & Usage

### Prerequisites
- Java JDK 8 or higher
- IDE (Eclipse, IntelliJ IDEA, VS Code) or command line

### Running the Project

#### Using Command Line:
```bash
# Navigate to src directory
cd src

# Compile
javac com/model/*.java com/service/*.java com/driver/*.java

# Run
java com.driver.Main
```

#### Using IDE:
1. Import the project
2. Right-click on `Main.java`
3. Select "Run as Java Application"

---

## 📊 Expected Output

```
Thread-0 got the lock and is performing the deposit operation on the Bank Account 1
Thread-0 after performing the deposit operation on the Bank Account 1 the current balance is 32000
Thread-2 got the lock and is performing the deposit operation on the Bank Account 1
Thread-2 after performing the deposit operation on the Bank Account 1 the current balance is 34000
Thread-1 got the lock and is performing the withdraw operation on the Bank Account 1
Thread-1 after performing the withdraw operation on the Bank Account 1 the current balance is 32000
Thread-1 did a transaction of Rupees-2000
```

### Transaction Flow Analysis

```
Initial Balance: 30,000

1. Thread-0 (DEPOSIT +2000):  30,000 → 32,000 ✓
2. Thread-2 (DEPOSIT +2000):  32,000 → 34,000 ✓
3. Thread-1 (WITHDRAW -2000): 34,000 → 32,000 ✓

Final Balance: 32,000 (Correct!)
```

**Note:** Thread execution order may vary between runs due to thread scheduling, but the final balance will always be mathematically correct.

---

## 🔑 Key Concepts

### 1. **Synchronization**
- Prevents concurrent access to critical sections
- Uses intrinsic locks (monitors) on objects
- Ensures visibility and atomicity

### 2. **Thread Safety**
- Multiple threads can safely access shared data
- No race conditions or data corruption
- Consistent state transitions

### 3. **Lock Acquisition**
```
Thread attempts operation
    ↓
Is lock available?
    ├─ YES → Acquire lock → Execute → Release lock
    └─ NO  → Wait → Retry
```

### 4. **Trade-offs**

| Aspect | Impact |
|--------|--------|
| **Performance** | ⚠️ Slower (threads wait for lock) |
| **Correctness** | ✅ Guaranteed data integrity |
| **Scalability** | ⚠️ Limited by serial execution |

**In banking systems:** Correctness > Performance

---

## 🎓 Learning Objectives

After studying this project, you should understand:

✅ Why thread synchronization is necessary  
✅ How to use the `synchronized` keyword  
✅ Where to place synchronization (model vs. thread class)  
✅ The trade-off between performance and data integrity  
✅ Real-world applications of thread safety (banking, e-commerce)  
✅ How to design thread-safe classes

---

## 🛠️ Possible Enhancements

- **Add transfer operation** between accounts
- **Implement ReentrantLock** for more control
- **Add transaction history** logging
- **Implement thread pools** for better resource management
- **Add unit tests** for concurrent scenarios
- **Use atomic variables** for simple operations
- **Add database persistence** with ACID transactions

---

## 📚 Further Reading

- [Java Concurrency in Practice](https://jcip.net/)
- [Oracle Java Concurrency Tutorial](https://docs.oracle.com/javase/tutorial/essential/concurrency/)
- [Synchronized Methods (Java Docs)](https://docs.oracle.com/javase/tutorial/essential/concurrency/syncmeth.html)

---

## 📝 License

This is an educational project demonstrating thread synchronization concepts.

---

## 👨‍💻 Author

**Barma Durga Ravalika**

---

## ⭐ Acknowledgments

This project demonstrates fundamental concepts in concurrent programming and is designed for educational purposes to understand thread safety in real-world scenarios like banking systems.

---

**Remember:** In production banking systems, use established frameworks and libraries (like Spring with transaction management) rather than manual synchronization for complex scenarios.