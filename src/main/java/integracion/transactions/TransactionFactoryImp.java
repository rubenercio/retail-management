package integracion.transactions;

public class TransactionFactoryImp extends TransactionFactory{
	@Override
	public Transaction generateTransaction() {
		return new TransactionMySQL();
	}
}
