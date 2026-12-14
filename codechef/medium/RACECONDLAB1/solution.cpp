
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