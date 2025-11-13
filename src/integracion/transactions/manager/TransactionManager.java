package integracion.transactions.manager;

import integracion.transactions.Transaction;

public abstract class TransactionManager {
	private static TransactionManager instance;

	public synchronized static TransactionManager getInstance() {
		if (instance == null) instance = new TransactionManagerImp();
		return instance;
	}

	public abstract Transaction createTransaction();

	public abstract Transaction getTransaction();

	public abstract void removeTransaction();
}
