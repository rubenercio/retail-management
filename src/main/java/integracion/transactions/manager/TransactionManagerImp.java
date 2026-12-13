package integracion.transactions.manager;

import java.util.concurrent.ConcurrentHashMap;

import integracion.transactions.Transaction;
import integracion.transactions.TransactionFactory;

public class TransactionManagerImp extends TransactionManager {
	private ConcurrentHashMap<Thread, Transaction> transactions;

	public TransactionManagerImp() {
		transactions = new ConcurrentHashMap<Thread, Transaction>();
	}
	
	@Override
	public Transaction createTransaction() {
		Transaction transaction = transactions.get(Thread.currentThread());
		if (transaction == null) {
			transaction = TransactionFactory.getInstance().generateTransaction();
			transactions.put(Thread.currentThread(), transaction);
		}
		return transaction;
	}

	@Override
	public Transaction getTransaction() {
		return transactions.get(Thread.currentThread());
	}

	@Override
	public void removeTransaction() {
		transactions.remove(Thread.currentThread());
		
	}

}
