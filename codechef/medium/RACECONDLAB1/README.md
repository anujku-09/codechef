# RACECONDLAB1

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Concurrent Account Ledger

A banking application processes account transactions using multiple threads.

Each worker thread performs a fixed transaction several times on the same shared `Account` object. Since all threads access and modify the same `balance` and `transactionCount`, concurrent execution can cause  **race conditions**  and produce incorrect results.

Your task is to make the `Account` class thread-safe using Java synchronization.

### Tasks

In `Codechef.java`, complete the following:

 **1. Make `TransactionWorker` a thread** 

Complete this class declaration:

```
class TransactionWorker ___________

```

so that `TransactionWorker`  **extends the Java `Thread` class**.

 **2. Complete `Account.processTransaction(long amount)`** 

Make the method `synchronized`.

For every transaction:

- add amount to balance
- increment transactionCount by 1

A positive `amount` represents a deposit and a negative `amount` represents a withdrawal.

 **3. Complete `Account.getBalance()`** 

Make the method `synchronized` and return the current value of `balance`.

 **4. Complete `Account.getTransactionCount()`** 

Make the method `synchronized` and return the current value of `transactionCount`.

### Input Format
- The first line contains two integers $B$ and $N$: $B$ — initial account balance $N$ — number of worker threads
- The next $N$ lines contain two integers $A_i$ and $R_i$: $A_i$ — amount added to or deducted from the balance $R_i$ — number of times the transaction is performed

 *A positive amount represents a deposit, while a negative amount represents a withdrawal.* 

### Output Format

Print:

```
Final Balance: <balance>
Transactions Processed: <count>

```

### Sample 1:
Input
Output

```
1000 4
10 1000
-5 2000
20 500
-2 2500
```

```
Final Balance: 6000
Transactions Processed: 6000
```

### Explanation:

The final balance is calculated as: $1000 + (10 \times 1000) + (-5 \times 2000) + (20 \times 500) + (-2 \times 2500) = 6000$

The total number of transactions processed is: $1000 + 2000 + 500 + 2500 = 6000$

All four worker threads operate concurrently on the same `Account` instance. The shared state (balance and transaction count) must be protected using synchronization mechanisms to prevent race conditions.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:46:18.935Z  

```cpp

            if (i % 100 == 0)
            account.processTransaction(amount);
        for (int i = 0; i < repetitions; i++)
        {
    {
    public void run()
    @Override

    }
        this.amount = amount;
        this.repetitions = repetitions;
            int repetitions)
    {
        this.account = account;
            long amount,
    private final int repetitions;

    TransactionWorker(
            Account account,
    private final long amount;
{
    private final Account account;
class TransactionWorker extends Thread

// TODO:
// TransactionWorker should extend the Thread Class
}
        // TODO: Safely return the transaction count.
        return transactionCount;
    }
    {
    public synchronized long getTransactionCount()
    }

        return balance;
        // TODO: Safely return the current balance.
    public synchronized long getBalance()
    {
        transactionCount++;
    }

        // Update the balance and transaction count.
        balance += amount;
    public synchronized void processTransaction(long amount)
    {
        // TODO: Make this method thread-safe.
    }

        transactionCount = 0;
        balance = initialBalance;
    {
    Account(long initialBalance)
{
    private long balance;
    private long transactionCount;

            {
                Thread.yield();
            }
```

---

[View on CodeChef](https://www.codechef.com/problems/RACECONDLAB1)