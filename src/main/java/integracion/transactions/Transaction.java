package integracion.transactions;

public interface Transaction {
	void start();
	
	void rollback();

	void commit();

	Object getResource();
}
